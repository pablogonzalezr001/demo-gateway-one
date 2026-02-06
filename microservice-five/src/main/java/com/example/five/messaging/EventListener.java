package com.example.five.messaging;

import com.example.five.config.RabbitConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class EventListener {

    private final RabbitTemplate rabbitTemplate;

    public EventListener(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    @RabbitListener(queues = RabbitConfig.QUEUE_ONE_TO_FIVE)
    public void handleEvent(String message) {
        System.out.println("Microservice Five received: " + message);
        String processedMessage = "PROCESSED_BY_FIVE: " + message.toUpperCase();

        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_NAME, RabbitConfig.ROUTING_KEY_FIVE, processedMessage);
        System.out.println("Microservice Five republished: " + processedMessage);
    }
}
