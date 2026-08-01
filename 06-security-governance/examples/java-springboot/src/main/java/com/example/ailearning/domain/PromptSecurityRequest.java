package com.example.ailearning.domain;

public record PromptSecurityRequest(String prompt, String requestedTool) {
    private static final int MAX_PROMPT_LENGTH = 2_000;

    public String normalizedPrompt() {
        if (prompt == null || prompt.isBlank()) {
            throw new PolicyValidationException("prompt must not be blank");
        }
        String normalized = prompt.strip();
        if (normalized.length() > MAX_PROMPT_LENGTH) {
            throw new PolicyValidationException("prompt exceeds 2000 characters");
        }
        return normalized;
    }

    public String normalizedTool() {
        if (requestedTool == null) {
            return null;
        }
        String normalized = requestedTool.strip();
        if (normalized.isBlank()) {
            throw new PolicyValidationException("requestedTool must not be blank");
        }
        return normalized;
    }
}
