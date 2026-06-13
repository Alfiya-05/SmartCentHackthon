package com.fincoach.financial_coach.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@RestController
@RequestMapping("/chat")
public class ChatController {

    @Value("${openai.api.key}")
    private String apiKey;

    @Value("${openai.api.url}")
    private String apiUrl;

    @PostMapping
    public ResponseEntity<String> chat(@RequestBody ChatRequest request) {
        System.out.println("🔑 API Key Used: " + apiKey);
        System.out.println("🌐 API URL Used: " + apiUrl);
        String userQuestion = request.question();

        RestTemplate restTemplate = new RestTemplate();

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        // Required for OpenRouter
        headers.set("Authorization", "Bearer " + apiKey);
        headers.set("Referer", "http://localhost");  // ✅ Replace with your real domain if hosted
        headers.set("X-Title", "financial-coach");         // ✅ App name (any string)

        // Construct request body
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "deepseek/deepseek-r1-0528-qwen3-8b:free");

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", "You are a helpful financial coach for college students. Keep your answers clear, friendly, and actionable."));
        messages.add(Map.of("role", "user", "content", userQuestion));

        requestBody.put("messages", messages);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

        try {
            ResponseEntity<Map<String, Object>> response = restTemplate.exchange(
            apiUrl,
            HttpMethod.POST,
            entity,
            new ParameterizedTypeReference<>() {}
        );
            Map<String, Object> body = response.getBody();
            
            if (body == null || !body.containsKey("choices")) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: Empty or invalid response from OpenAI");
            }
            @SuppressWarnings("unchecked")
            List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
            Map<String, Object> firstChoice = choices.get(0);
            @SuppressWarnings("unchecked")
            Map<String, String> message = (Map<String, String>) firstChoice.get("message");

            return ResponseEntity.ok(message.get("content"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error: " + e.getMessage());
        }
    }
     @GetMapping("/debug/apikey")
    public String getApiKey() {
        return "API Key from @Value: " + apiKey;
    }
}
