package com.marcusferreira.post.service.domain.service

import com.marcusferreira.post.service.api.model.PageDTO
import com.marcusferreira.post.service.api.model.PostInput
import com.marcusferreira.post.service.api.model.PostOutput
import com.marcusferreira.post.service.api.model.PostSummaryOutput
import com.marcusferreira.post.service.commons.IdGenerator
import com.marcusferreira.post.service.domain.message.PostProcessingMessage
import com.marcusferreira.post.service.domain.message.PostProcessingResultMessage
import com.marcusferreira.post.service.domain.model.Post
import com.marcusferreira.post.service.domain.repository.PostRepository
import com.marcusferreira.post.service.infra.rabbitmq.RabbitMQExchangeConfig.Companion.EXCHANGE_NAME
import com.marcusferreira.post.service.infra.rabbitmq.RabbitMQQueueConfig.Companion.RK_PROCESS_POST
import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.data.domain.Pageable
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException
import java.util.UUID

@Service
class PostService(
    private val postRepository: PostRepository,
    private val rabbitTemplate: RabbitTemplate,
) {

    companion object {
        val log = LoggerFactory.getLogger(PostService::class.java)
    }

    fun save(input: PostInput): PostOutput {
        val post = postRepository.save(
            Post(
                id = IdGenerator.generateTimeBasedUUID(),
                title = input.title,
                body = input.body,
                author = input.author,
            )
        )
        val postMessage = PostProcessingMessage(
            postId = post.id,
            postBody = post.body,
        )
        log.info("Sending message: {}", postMessage)
        rabbitTemplate.convertAndSend(
            EXCHANGE_NAME,
            RK_PROCESS_POST,
            postMessage
        )
        return PostOutput(
            id = post.id,
            title = post.title,
            body = post.body,
            author = post.author,
            wordCount = post.wordCount,
            calculatedValue = post.calculatedValue
        )
    }

    fun findAll(pageable: Pageable): PageDTO<PostSummaryOutput> {
        val page = postRepository.findAll(pageable)
        val content = page.content.map { post -> PostSummaryOutput(
            id = post.id,
            title = post.title,
            summary = extractPreview(post.body),
            author = post.author,
        ) }
        return PageDTO(
            content = content,
            page = page.pageable.pageNumber,
            size = page.pageable.pageSize,
            totalElements = page.totalElements ,
            totalPages = page.totalPages ,
        )
    }

    fun findById(id: UUID): PostOutput {
        val post = postRepository.findById(id)
            .orElseThrow { ResponseStatusException(HttpStatus.NOT_FOUND) }
        return PostOutput(
            id = post.id,
            title = post.title,
            body = post.body,
            author = post.author,
            wordCount = post.wordCount,
            calculatedValue = post.calculatedValue
        )
    }

    fun saveResult(message: PostProcessingResultMessage) {
        log.info("Received message: {}", message)
        postRepository.findById(message.postId)
            .ifPresentOrElse(
                { post ->
                    post.wordCount = message.wordCount
                    post.calculatedValue = message.calculatedValue
                    postRepository.save(post)
                },
                {
                    log.info(
                        "Post nao encontrado: postId {} wordCount {} calculatedValue {}",
                        message.postId,
                        message.wordCount,
                        message.calculatedValue
                    )
                })
    }

    fun extractPreview(content: String): String =
        content.lineSequence()
            .take(3)
            .joinToString("\n")

}