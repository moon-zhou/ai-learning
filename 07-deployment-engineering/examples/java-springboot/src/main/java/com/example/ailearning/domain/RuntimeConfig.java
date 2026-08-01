package com.example.ailearning.domain;

import java.net.URI;
import java.time.Duration;
import java.util.Map;

public record RuntimeConfig(
        URI modelBaseUrl,
        String environmentName,
        Duration requestTimeout,
        String modelApiKey) {
    public RuntimeConfig {
        if (modelBaseUrl == null) {
            throw new ConfigurationException("ai.model.base-url is required");
        }
        String scheme = modelBaseUrl.getScheme();
        if ((scheme == null || (!scheme.equals("http") && !scheme.equals("https"))) || modelBaseUrl.getHost() == null) {
            throw new ConfigurationException("ai.model.base-url must be an http(s) URL");
        }
        if (environmentName == null || environmentName.isBlank()) {
            throw new ConfigurationException("ai.model.environment-name is required");
        }
        if (requestTimeout == null || requestTimeout.isNegative() || requestTimeout.isZero() || requestTimeout.compareTo(Duration.ofSeconds(60)) > 0) {
            throw new ConfigurationException("ai.model.request-timeout must be between 1 and 60 seconds");
        }
    }

    public Map<String, Object> safeConfig() {
        return Map.of(
                "modelBaseUrl", modelBaseUrl.toString(),
                "environmentName", environmentName,
                "requestTimeoutSeconds", requestTimeout.toSeconds(),
                "modelApiKey", modelApiKey == null || modelApiKey.isBlank() ? "[NOT_SET]" : "[REDACTED]");
    }
}
