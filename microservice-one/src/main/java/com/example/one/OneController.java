package com.example.one;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.util.concurrent.StructuredTaskScope;
import java.util.concurrent.StructuredTaskScope.Subtask;

@RestController
@RequestMapping("/api/one")
public class OneController {

    private final RestClient restClient;
    private final RabbitTemplate rabbitTemplate;

    @Value("${microservice.two.url}")
    private String microserviceTwoUrl;

    public OneController(RestClient.Builder builder,
            org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate) {
        this.restClient = builder.baseUrl(microserviceTwoUrl).build();
        this.rabbitTemplate = rabbitTemplate;
    }

    @GetMapping("/hello")
    public OneResponse hello() {
        return new OneResponse("Hola desde Microservicio One corriendo en Java 23!");
    }

    @GetMapping("/composite")
    public CompositeResponse composite() {
        try (var scope = new StructuredTaskScope.ShutdownOnFailure()) {

            // Tarea 1: Llamar a microservice-two
            Subtask<TwoResponse> taskTwo = scope.fork(() -> restClient.get()
                    .uri("/api/two/message")
                    .retrieve()
                    .body(TwoResponse.class));

            // Tarea 2: Tarea local simulada
            Subtask<String> taskLocal = scope.fork(() -> {
                // Simulación de proceso
                return "Proceso Local en One";
            });

            scope.join();
            scope.throwIfFailed();

            return new CompositeResponse(taskLocal.get(), taskTwo.get());

        } catch (Exception e) {
            throw new RuntimeException("Error en Structured Concurrency: " + e.getMessage(), e);
        }
    }
}

record OneResponse(String message) {
}

record TwoResponse(String content) {
}

record CompositeResponse(String localResult, TwoResponse remoteResult) {
    @org.springframework.web.bind.annotation.PostMapping("/publish-event")
    public String publishEvent(
            @org.springframework.web.bind.annotation.RequestBody java.util.Map<String, String> payload) {
        String message = payload.getOrDefault("data", "default-message");
        rabbitTemplate.convertAndSend(com.example.one.config.RabbitConfig.EXCHANGE_NAME, "event.one.created", message);
        return "Message published: " + message;
    }
}
