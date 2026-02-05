package com.example.one;

import com.github.tomakehurst.wiremock.client.WireMock;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.contract.wiremock.AutoConfigureWireMock;
import org.springframework.test.web.servlet.MockMvc;

import static com.github.tomakehurst.wiremock.client.WireMock.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT, properties = {
        "microservice.two.url=http://localhost:${wiremock.server.port}"
})
@AutoConfigureWireMock(port = 0)
@AutoConfigureMockMvc
class OneIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void shouldReturnCompositeResponse() throws Exception {
        // Stub de Microservice Two
        stubFor(WireMock.get(urlEqualTo("/api/two/message"))
                .willReturn(aResponse()
                        .withHeader("Content-Type", "application/json")
                        .withBody("{\"content\": \"Mocked Two Response\"}")));

        // Test del endpoint composite de One
        mockMvc.perform(get("/api/one/composite"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.localResult").value("Proceso Local en One"))
                .andExpect(jsonPath("$.remoteResult.content").value("Mocked Two Response"));
    }
}
