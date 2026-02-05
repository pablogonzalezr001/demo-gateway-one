package com.example.three;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;
import org.springframework.beans.factory.annotation.Value;

@SpringBootApplication
public class ThreeApplication {

    public static void main(String[] args) {
        SpringApplication.run(ThreeApplication.class, args);
    }

    @Bean
    RestClient restClient(RestClient.Builder builder, @Value("${microservice.four.url}") String url) {
        return builder.baseUrl(url).build();
    }
}
