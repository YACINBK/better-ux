package com.example.ux_beta;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

@Service
public class LLMService {
    private final RestTemplate restTemplate = new RestTemplate();
    private final String fastApiUrl = "http://localhost:8000/query";

    public QueryResponse queryLLM(QueryRequest request) {
        ResponseEntity<QueryResponse> response = restTemplate.postForEntity(
            fastApiUrl, request, QueryResponse.class
        );
        return response.getBody();
    }
} 