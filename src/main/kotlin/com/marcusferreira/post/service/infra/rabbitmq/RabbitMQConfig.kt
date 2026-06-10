package com.marcusferreira.post.service.infra.rabbitmq

import org.springframework.amqp.rabbit.connection.ConnectionFactory
import org.springframework.amqp.rabbit.core.RabbitAdmin
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitMQConfig {

    @Bean
    fun rabbitAdmin(factory: ConnectionFactory): RabbitAdmin {
        return RabbitAdmin(factory)
    }

}