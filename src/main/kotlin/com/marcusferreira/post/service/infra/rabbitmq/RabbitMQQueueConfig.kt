package com.marcusferreira.post.service.infra.rabbitmq

import com.marcusferreira.post.service.infra.rabbitmq.RabbitMQExchangeConfig.Companion.DLX_NAME
import org.springframework.amqp.core.Queue
import org.springframework.amqp.core.QueueBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitMQQueueConfig {

    companion object {
        const val TEXT_PROCESSOR_NAME = "text-processor-service.post-processing.v1"
        const val TEXT_PROCESSOR_QUEUE = "$TEXT_PROCESSOR_NAME.q"
        const val TEXT_PROCESSOR_DLQ = "$TEXT_PROCESSOR_NAME.dlq"
        const val POST_RESULT_NAME = "post-service.post-processing-result.v1"
        const val POST_RESULT_QUEUE = "$POST_RESULT_NAME.q"
        const val POST_RESULT_DLQ = "$POST_RESULT_NAME.dlq"
        const val RK_PROCESS_POST = "process-post"
        const val RK_POST_RESULT = "post-result"
    }

    @Bean
    fun textProcessorQueue(): Queue {
        val args = mapOf(
            "x-dead-letter-exchange" to RabbitMQExchangeConfig.DLX_NAME,
            "x-dead-letter-routing-key" to "dead.$RK_PROCESS_POST"
        )
        return QueueBuilder
            .durable(TEXT_PROCESSOR_QUEUE)
            .withArguments(args)
            .build()
    }
    @Bean
    fun textProcessorDlq(): Queue =
        QueueBuilder.durable(TEXT_PROCESSOR_DLQ).build()

    @Bean
    fun postResultQueue(): Queue {
        val args = mapOf(
            "x-dead-letter-exchange" to DLX_NAME,
            "x-dead-letter-routing-key" to "dead.$RK_POST_RESULT"
        )
        return QueueBuilder
            .durable(POST_RESULT_QUEUE)
            .withArguments(args)
            .build()
    }

    @Bean
    fun postResultDlq(): Queue =
        QueueBuilder.durable(POST_RESULT_DLQ)
            .build()

}