package com.example.five.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_NAME = "microservices.exchange";
    public static final String QUEUE_ONE_TO_FIVE = "queue.one.to.five";
    public static final String QUEUE_FIVE_TO_THREE = "queue.five.to.three";

    public static final String ROUTING_KEY_ONE = "event.one.created";
    public static final String ROUTING_KEY_FIVE = "event.five.processed";

    @Bean
    public TopicExchange exchange() {
        return new TopicExchange(EXCHANGE_NAME);
    }

    @Bean
    public Queue queueOneToFive() {
        return new Queue(QUEUE_ONE_TO_FIVE);
    }

    @Bean
    public Queue queueFiveToThree() {
        return new Queue(QUEUE_FIVE_TO_THREE);
    }

    @Bean
    public Binding bindingOneToFive(Queue queueOneToFive, TopicExchange exchange) {
        return BindingBuilder.bind(queueOneToFive).to(exchange).with(ROUTING_KEY_ONE);
    }

    @Bean
    public Binding bindingFiveToThree(Queue queueFiveToThree, TopicExchange exchange) {
        return BindingBuilder.bind(queueFiveToThree).to(exchange).with(ROUTING_KEY_FIVE);
    }
}
