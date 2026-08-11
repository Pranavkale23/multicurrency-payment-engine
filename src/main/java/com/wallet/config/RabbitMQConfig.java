package com.wallet.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.fasterxml.jackson.databind.ObjectMapper;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE_NAME = "transaction-exchange";
    public static final String EMAIL_RECEIPT_QUEUE = "email-receipt-queue";
    public static final String WEBHOOK_QUEUE = "webhook-queue";
    public static final String ROUTING_KEY = "transaction.event.*";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue emailReceiptQueue() {
        return new Queue(EMAIL_RECEIPT_QUEUE, true);
    }

    @Bean
    public Queue webhookQueue() {
        return new Queue(WEBHOOK_QUEUE, true);
    }

    @Bean
    public Binding emailReceiptBinding(Queue emailReceiptQueue, TopicExchange exchange) {
        return BindingBuilder.bind(emailReceiptQueue).to(exchange).with(ROUTING_KEY);
    }

    @Bean
    public Binding webhookBinding(Queue webhookQueue, TopicExchange exchange) {
        return BindingBuilder.bind(webhookQueue).to(exchange).with(ROUTING_KEY);
    }

    @Bean
    public MessageConverter jsonMessageConverter(ObjectMapper objectMapper) {
        return new Jackson2JsonMessageConverter(objectMapper);
    }

    @Bean
    public ObjectMapper objectMapper() {
        return new ObjectMapper();
    }
}
