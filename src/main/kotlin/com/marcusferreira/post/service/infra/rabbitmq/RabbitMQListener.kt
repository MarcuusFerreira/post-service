package com.marcusferreira.post.service.infra.rabbitmq

import com.marcusferreira.post.service.domain.message.PostProcessingMessage
import com.marcusferreira.post.service.domain.message.PostProcessingResultMessage
import com.marcusferreira.post.service.domain.service.PostService
import com.marcusferreira.post.service.infra.rabbitmq.RabbitMQQueueConfig.Companion.POST_RESULT_QUEUE
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.messaging.handler.annotation.Payload
import org.springframework.stereotype.Component

@Component
class RabbitMQListener(
    private val postService: PostService,
) {

    @RabbitListener(queues = [POST_RESULT_QUEUE])
    fun handlePostResult(
        @Payload message: PostProcessingResultMessage
    ) {
        postService.saveResult(message)
    }

}