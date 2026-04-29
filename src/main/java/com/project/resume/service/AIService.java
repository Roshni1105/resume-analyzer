package com.project.resume.service;

import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

@Service
public class AIService {

    @Value("${gemini.api.key}")
    private String apiKey;

    public String analyze(String resumeText) {

        try {

            String url = "https://generativelanguage.googleapis.com/v1/models/gemini-2.5-flash:generateContent?key=" + apiKey;

            RestTemplate restTemplate = new RestTemplate();

            // 👉 Large resume trim (important)
            if (resumeText.length() > 3000) {
                resumeText = resumeText.substring(0, 3000);
            }

            // 👉 Prompt
            JSONObject textPart = new JSONObject();
            textPart.put("text",
                    "Analyze this resume and give:\n" +
                            "1. Strengths\n" +
                            "2. Weaknesses\n" +
                            "3. Suggestions\n" +
                            "4. ATS Score\n\n" +
                            "Resume:\n" + resumeText
            );

            JSONArray parts = new JSONArray();
            parts.put(textPart);

            JSONObject content = new JSONObject();
            content.put("parts", parts);

            JSONArray contents = new JSONArray();
            contents.put(content);

            JSONObject requestBody = new JSONObject();
            requestBody.put("contents", contents);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.set("User-Agent", "Mozilla/5.0");

            HttpEntity<String> request =
                    new HttpEntity<>(requestBody.toString(), headers);

            // 🔥 RETRY LOGIC (503 fix)
            for (int i = 0; i < 5; i++) {
                try {

                    System.out.println("Trying request... attempt " + (i + 1));

                    ResponseEntity<String> response =
                            restTemplate.postForEntity(url, request, String.class);

                    JSONObject jsonResponse = new JSONObject(response.getBody());

                    // ✅ Safe parsing
                    if (jsonResponse.has("candidates")) {
                        return jsonResponse
                                .getJSONArray("candidates")
                                .getJSONObject(0)
                                .getJSONObject("content")
                                .getJSONArray("parts")
                                .getJSONObject(0)
                                .getString("text");
                    } else {
                        return "No response from AI";
                    }

                } catch (org.springframework.web.client.HttpServerErrorException e) {

                    if (e.getStatusCode().value() == 503) {
                        System.out.println("Server busy... retrying");
                        Thread.sleep(3000); // wait 3 sec
                    } else {
                        throw e;
                    }
                }
            }

            return "⚠️ Server busy, please try again after a few seconds.";

        } catch (Exception e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
}