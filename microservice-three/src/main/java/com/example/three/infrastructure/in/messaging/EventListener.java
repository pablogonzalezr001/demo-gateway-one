package com.example.three.infrastructure.in.messaging;

import com.example.three.application.ProcessService;
import com.example.three.config.RabbitConfig;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class EventListener {

    private final ProcessService processService;

    public EventListener(ProcessService processService) {
        this.processService = processService;
    }

    @RabbitListener(queues = RabbitConfig.QUEUE_FIVE_TO_THREE)
    public void handleEvent(String message) {
        System.out.println("Microservice Three received: " + message);
        processService.processEvent(message);
    }
}
