package com.example.authapi.service;

import com.example.authapi.dto.ProcessRequest;
import com.example.authapi.dto.ProcessResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class DataApiClient {

    private final RestClient restClient;
    private final String internalToken;

    public DataApiClient(
            @Value("${data-api.base-url}") String baseUrl,
            @Value("${data-api.internal-token}") String internalToken) {

        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();

        this.internalToken = internalToken;
    }

    public ProcessResponse transform(String text) {

        return restClient.post()
                .uri("/api/transform")
                .header("X-Internal-Token", internalToken)
                .body(new ProcessRequest(text))
                .retrieve()
                .body(ProcessResponse.class);
    }
}