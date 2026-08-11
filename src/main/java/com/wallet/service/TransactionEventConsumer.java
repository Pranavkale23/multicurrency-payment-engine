package com.wallet.service;

import com.wallet.event.TransactionEvent;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import com.wallet.config.RabbitMQConfig;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TransactionEventConsumer {

    private final EmailService emailService;

    public TransactionEventConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = RabbitMQConfig.EMAIL_RECEIPT_QUEUE)
    public void consumeTransactionEvent(TransactionEvent event) {
        log.info("Consumed transaction event for email receipt: TX ID {}", event.getTransactionId());
        
        try {
            emailService.sendReceipt(event);
        } catch (Exception e) {
            log.error("Failed to send email receipt for TX ID {}", event.getTransactionId(), e);
        }
    }
}
