package com.example.ailearning.infrastructure;

import com.example.ailearning.config.AiModelProperties;
import com.example.ailearning.domain.ConfigurationException;
import com.example.ailearning.domain.RuntimeConfig;
import com.example.ailearning.domain.RuntimeConfigProvider;
import java.net.URI;
import java.time.Duration;
import org.springframework.stereotype.Component;

@Component
public class SpringRuntimeConfigProvider implements RuntimeConfigProvider {
    private final AiModelProperties properties;

    public SpringRuntimeConfigProvider(AiModelProperties properties) {
        this.properties = properties;
    }

    @Override
    public RuntimeConfig load() {
        if (properties.baseUrl() == null || properties.baseUrl().isBlank()) {
            throw new ConfigurationException("ai.model.base-url is required");
        }
        int timeoutSeconds = properties.requestTimeoutSeconds() == null ? 10 : properties.requestTimeoutSeconds();
        return new RuntimeConfig(
                URI.create(properties.baseUrl()),
                properties.environmentName() == null ? "dev" : properties.environmentName(),
                Duration.ofSeconds(timeoutSeconds),
                properties.apiKey());
    }
}
