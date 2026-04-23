package com.devcoach.server.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import com.devcoach.server.model.CodeSubmission;

import java.util.*;

@Service
public class CompareService {

    private final RestTemplate restTemplate;

    @Autowired
    private MongoTemplate mongoTemplate;

    private final String AI_URL = "http://127.0.0.1:8000/compare-code";

    public CompareService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, Object> compareCode(String oldCode, String newCode) {

        Map<String, Object> result = new HashMap<>();

        try {
            // ---------------- AI CALL ----------------
            Map<String, String> request = new HashMap<>();
            request.put("oldCode", oldCode);
            request.put("newCode", newCode);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, String>> entity =
                    new HttpEntity<>(request, headers);

            ResponseEntity<Map> response =
                    restTemplate.postForEntity(AI_URL, entity, Map.class);

            if (response.getBody() != null) {
                result = response.getBody();
            }

        } catch (Exception e) {
            result.put("error", "AI service failed");
            result.put("details", e.getMessage());
        }

        // ---------------- SCORE ENGINE ----------------
        int oldScore = calculateScore(oldCode);
        int newScore = calculateScore(newCode);
        int improvement = newScore - oldScore;

        List<String> improvements = new ArrayList<>();
        List<String> regressions = new ArrayList<>();

        if (improvement > 15) {
            improvements.add("Major improvement in structure and readability");
        } else if (improvement > 0) {
            improvements.add("Small improvement in code quality");
        } else if (improvement < 0) {
            regressions.add("Code quality decreased due to complexity or errors");
        } else {
            improvements.add("No significant change detected");
        }

        result.put("oldScore", oldScore);
        result.put("newScore", newScore);
        result.put("improvement", improvement);
        result.put("improvements", improvements);
        result.put("regressions", regressions);

        // ---------------- SAVE TO MONGODB ----------------
        try {
            CodeSubmission log = new CodeSubmission();

            log.setType("compare");
            log.setOldCode(oldCode);
            log.setNewCode(newCode);
            log.setOldScore(oldScore);
            log.setNewScore(newScore);
            log.setImprovement(improvement);
            log.setResponse(result);
            log.setTimestamp(System.currentTimeMillis());

            mongoTemplate.save(log, "code_submissions");

        } catch (Exception e) {
            System.out.println("❌ Mongo save error: " + e.getMessage());
        }

        return result;
    }

    // ---------------- REALISTIC SCORE ENGINE ----------------
    private int calculateScore(String code) {

        if (code == null || code.trim().isEmpty()) {
            return 0;
        }

        int score = 100;
        String lower = code.toLowerCase();

        // 🚨 ERROR DETECTION (STRONG PENALTY)
        if (lower.contains("error") ||
                lower.contains("exception") ||
                lower.contains("null") ||
                lower.contains("undefined") ||
                lower.contains("fail")) {

            score -= 35;
        }

        // 🔧 STRUCTURE CHECK
        if (!code.contains("{") || !code.contains("}")) {
            score -= 15;
        }

        if (!code.contains(";")) {
            score -= 10;
        }

        // 🔁 COMPLEXITY ANALYSIS
        int forCount = code.split("for").length - 1;
        int whileCount = code.split("while").length - 1;
        int ifCount = code.split("if").length - 1;

        score -= forCount * 7;
        score -= whileCount * 9;

        if (ifCount > 6) {
            score -= 10;
        }

        // 📏 LENGTH ANALYSIS
        if (code.length() < 20) {
            score -= 20;
        }

        if (code.length() > 200) {
            score -= 8;
        }

        if (code.length() > 400) {
            score -= 15;
        }

        // 👍 GOOD PRACTICES
        if (lower.contains("return")) {
            score += 5;
        }

        if (lower.contains("try") && lower.contains("catch")) {
            score += 10;
        }

        if (lower.contains("public") || lower.contains("function")) {
            score += 5;
        }

        // ⚠️ BAD PATTERNS
        int badPatterns = 0;

        if (lower.contains("error")) badPatterns++;
        if (lower.contains("hack")) badPatterns++;
        if (lower.contains("todo")) badPatterns++;
        if (lower.contains("fixme")) badPatterns++;

        score -= badPatterns * 12;

        // 🔒 FINAL LIMIT
        return Math.max(0, Math.min(100, score));
    }
}