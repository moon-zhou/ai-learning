package com.example.ailearning.domain;

import java.util.Map;
import java.util.Optional;

/** Safe observation record that excludes raw prompts, tokens and payloads. */
public record Observation(
        String traceId,
        String stepName,
        StepStatus status,
        Long latencyMs,
        Map<String, String> metadata,
        Optional<String> errorMessage
) {
    public Observation {
        traceId = requireText(traceId, "traceId");
        stepName = requireText(stepName, "stepName");
        if (latencyMs == null || latencyMs < 0L) {
            throw new IllegalArgumentException("latencyMs must not be negative");
        }
        metadata = Map.copyOf(metadata);
        errorMessage = errorMessage == null ? Optional.empty() : errorMessage;
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value.trim();
    }
}
