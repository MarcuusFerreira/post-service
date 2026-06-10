package com.marcusferreira.post.service.infra.rabbitmq

import com.marcusferreira.post.service.infra.rabbitmq.RabbitMQQueueConfig.Companion.RK_POST_RESULT
import com.marcusferreira.post.service.infra.rabbitmq.RabbitMQQueueConfig.Companion.RK_PROCESS_POST
import org.springframework.amqp.core.Binding
import org.springframework.amqp.core.BindingBuilder
import org.springframework.amqp.core.DirectExchange
import org.springframework.amqp.core.Queue
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitMQBindingConfig {

    @Bean
    fun textProcessorBinding(
        textProcessorQueue: Queue,
        textPostProcessingExchange: DirectExchange
    ): Binding =
        BindingBuilder
            .bind(textProcessorQueue)
            .to(textPostProcessingExchange)
            .with(RK_PROCESS_POST)

    @Bean
    fun textProcessorDlqBinding(
        textProcessorDlq: Queue,
        deadLetterExchange: DirectExchange,
    ): Binding =
        BindingBuilder
            .bind(textProcessorDlq)
            .to(deadLetterExchange)
            .with("dead.$RK_PROCESS_POST")

    @Bean
    fun postResultBinding(
        postResultQueue: Queue,
        textPostProcessingExchange: DirectExchange
    ): Binding =
        BindingBuilder
            .bind(postResultQueue)
            .to(textPostProcessingExchange)
            .with(RK_POST_RESULT)

    @Bean
    fun postResultDlqBinding(
        postResultDlq: Queue,
        deadLetterExchange: DirectExchange,
    ): Binding =
        BindingBuilder
            .bind(postResultDlq)
            .to(deadLetterExchange)
            .with("dead.${RK_POST_RESULT}")

}