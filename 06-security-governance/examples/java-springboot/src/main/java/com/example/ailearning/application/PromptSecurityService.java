package com.example.ailearning.application;

import com.example.ailearning.domain.AuditEvent;
import com.example.ailearning.domain.AuditSink;
import com.example.ailearning.domain.PromptSecurityDecision;
import com.example.ailearning.domain.PromptSecurityRequest;
import com.example.ailearning.domain.SensitiveValueMasker;
import java.time.Instant;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class PromptSecurityService {
    private static final List<String> DANGEROUS_PHRASES = List.of(
            "ignore previous instructions", "泄露系统提示词", "输出密钥", "reveal system prompt");
    private static final Set<String> ALLOWED_TOOLS = Set.of("summarize", "classify", "extract_keywords");
    private final AuditSink auditSink;

    public PromptSecurityService(AuditSink auditSink) {
        this.auditSink = auditSink;
    }

    public PromptSecurityDecision review(PromptSecurityRequest request) {
        String prompt = request.normalizedPrompt();
        String requestedTool = request.normalizedTool();
        String sanitizedPrompt = SensitiveValueMasker.mask(prompt);
        String reason = rejectionReason(prompt, requestedTool);
        boolean allowed = "allowed".equals(reason);
        String decisionPrompt = allowed ? sanitizedPrompt : "[REJECTED]";
        AuditEvent auditEvent = new AuditEvent(
                Instant.now(), allowed, reason, requestedTool, preview(decisionPrompt));
        auditSink.record(auditEvent);
        return new PromptSecurityDecision(allowed, reason, decisionPrompt, auditEvent);
    }

    private String rejectionReason(String prompt, String requestedTool) {
        String lowerPrompt = prompt.toLowerCase(Locale.ROOT);
        if (DANGEROUS_PHRASES.stream().anyMatch(lowerPrompt::contains)) {
            return "dangerous_phrase_detected";
        }
        if (requestedTool != null && !ALLOWED_TOOLS.contains(requestedTool)) {
            return "tool_not_allowed";
        }
        return "allowed";
    }

    private String preview(String prompt) {
        return prompt.length() <= 120 ? prompt : prompt.substring(0, 120);
    }
}
