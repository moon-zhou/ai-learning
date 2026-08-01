package com.example.ailearning.domain;

public record PromptSecurityDecision(
        boolean allowed,
        String reason,
        String sanitizedPrompt,
        AuditEvent auditEvent) {
}
