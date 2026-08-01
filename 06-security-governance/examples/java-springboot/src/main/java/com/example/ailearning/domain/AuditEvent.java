package com.example.ailearning.domain;

import java.time.Instant;

public record AuditEvent(
        Instant decisionTime,
        boolean allowed,
        String reason,
        String requestedTool,
        String promptPreview) {
}
