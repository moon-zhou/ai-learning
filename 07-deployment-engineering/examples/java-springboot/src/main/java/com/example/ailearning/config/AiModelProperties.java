package com.example.ailearning.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "ai.model")
public record AiModelProperties(
        String baseUrl,
        String environmentName,
        Integer requestTimeoutSeconds,
        String apiKey) {
}
