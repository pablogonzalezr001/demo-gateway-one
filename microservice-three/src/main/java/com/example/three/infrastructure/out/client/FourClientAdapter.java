package com.example.three.infrastructure.out.client;

import com.example.three.domain.port.ExternalService;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class FourClientAdapter implements ExternalService {

    private final RestClient restClient;

    public FourClientAdapter(RestClient restClient) {
        this.restClient = restClient;
    }

    @Override
    public String fetchData() {
        return restClient.get()
                .uri("/api/four/data")
                .retrieve()
                .body(FourResponse.class)
                .data();
    }
}

record FourResponse(String data) {
}
