package com.example.spring_demo;

import com.example.practicalspringai.SpringDemoApplication;
import com.example.practicalspringai.SupportResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = SpringDemoApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SupportIntegrationTests {

    @LocalServerPort
    private int port;


    private RestTemplate restTemplate;

    @BeforeEach
    void setUp() {
        restTemplate = new RestTemplate();

    }

    @Test
    void orderStatusQuestionCallsToolAndReturnsOrderId() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        HttpEntity<String> request = new HttpEntity<>("What is the status of order ORD-12345?", headers);

        SupportResponse response = restTemplate.postForObject(
                "http://localhost:" +port+"/support/chat",
                request,
                SupportResponse.class);

        assertThat(response).isNotNull();
        assertThat(response.orderId()).isEqualTo("ORD-12345");
        assertThat(response.answer()).isNotBlank();
    }

    @Test
    void followUpQuestionResolvesPronounFromMemory() {
        String conversationId = "test-" + UUID.randomUUID();


        URI uri = UriComponentsBuilder.fromUri(URI.create("http://localhost:" +port+"/support/chat"))
                .queryParam("conversationId", conversationId)
                .build()
                .toUri();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);

        // First turn
        HttpEntity<String> request1 = new HttpEntity<>("What is the status of order ORD-12345?", headers);
        restTemplate.postForObject(uri, request1, SupportResponse.class);

        // Second turn
        HttpEntity<String> request2 = new HttpEntity<>("Can I return it?", headers);
        SupportResponse response = restTemplate.postForObject(uri, request2, SupportResponse.class);

        assertThat(response).isNotNull();
        assertThat(response.answer()).containsIgnoringCase("return");
        assertThat(response.answer()).containsIgnoringCase("30 days");
    }
}
