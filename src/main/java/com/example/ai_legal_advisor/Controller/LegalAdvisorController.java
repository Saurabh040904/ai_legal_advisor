package com.example.ai_legal_advisor.Controller;

import java.util.Map;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class LegalAdvisorController {

    @PostMapping("/legal-advice")
    public String getLegalAdvice(@RequestBody Map<String, String> payload) {
        try {
            String url = "http://localhost:5001/legal-advice";
            RestTemplate restTemplate = new RestTemplate();

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, String>> entity = new HttpEntity<>(payload, headers);
            ResponseEntity<String> response = restTemplate.postForEntity(url, entity, String.class);

            return response.getBody();

        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\": \"Failed to connect to Python service: " + e.getMessage() + "\"}";
        }
    }
}
