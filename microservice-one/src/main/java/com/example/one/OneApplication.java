package com.example.one;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestClient;

@SpringBootApplication
public class OneApplication {

    public static void main(String[] args) {
        SpringApplication.run(OneApplication.class, args);
    }

    @Bean
    RestClient restClient(RestClient.Builder builder, @Value("${microservice.two.url}") String twoUrl) {
        return builder.baseUrl(twoUrl).build();
    }
}
