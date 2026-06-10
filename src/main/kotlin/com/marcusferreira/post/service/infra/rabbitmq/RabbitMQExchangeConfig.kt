package com.marcusferreira.post.service.infra.rabbitmq

import org.springframework.amqp.core.DirectExchange
import org.springframework.amqp.core.ExchangeBuilder
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitMQExchangeConfig {

    companion object {
        const val EXCHANGE_NAME = "text-post-processing.process.v1.e"
        const val DLX_NAME = "text-post-processing.process.v1.dlx"
    }


    @Bean
    fun textPostProcessingExchange(): DirectExchange {
        return ExchangeBuilder
            .directExchange(EXCHANGE_NAME)
            .durable(true)
            .build()
    }

    @Bean
    fun deadLetterExchange(): DirectExchange {
        return ExchangeBuilder
            .directExchange(DLX_NAME)
            .durable(true)
            .build()
    }

}