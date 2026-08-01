package com.example.ailearning.domain;

public record SummaryPromptRequest(String text) {
    public String normalizedText() {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("text must not be blank");
        }
        return text.trim();
    }
}
