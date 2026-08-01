package com.example.ailearning.domain;

import java.util.Map;

public record HealthReport(
        String status,
        Map<String, Object> safeConfig,
        Map<String, DependencyStatus> dependencies) {
}
