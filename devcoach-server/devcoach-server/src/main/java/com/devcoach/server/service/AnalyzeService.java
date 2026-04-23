package com.devcoach.server.service;

import com.devcoach.server.model.CodeSubmission;
import com.devcoach.server.repository.CodeSubmissionRepository;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
public class AnalyzeService {

    private final RestTemplate restTemplate;
    private final CodeSubmissionRepository repository;

    private final String AI_URL = "http://127.0.0.1:8000/analyze-code";

    public AnalyzeService(RestTemplate restTemplate,
                          CodeSubmissionRepository repository) {
        this.restTemplate = restTemplate;
        this.repository = repository;
    }

    public Map<String, Object> callAIService(String code) {

        Map<String, Object> result;

        try {
            Map<String, String> request = new HashMap<>();
            request.put("code", code);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, String>> entity =
                    new HttpEntity<>(request, headers);

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(AI_URL, entity, Map.class);

            result = response.getBody();

        } catch (Exception e) {
            result = new HashMap<>();
            result.put("error", "AI service failed");
            result.put("details", e.getMessage());
        }

        // ✅ SAVE TO MONGODB
        try {
            CodeSubmission log = new CodeSubmission();
            log.setType("analyze");
            log.setCode(code);
            log.setTimestamp(System.currentTimeMillis());
            log.setResponse(result.toString());
            repository.save(log);

        } catch (Exception e) {
            System.out.println("Mongo save error: " + e.getMessage());
        }

        return result;
    }
}