from app.domain.security_policy import (
    ALLOWED_TOOLS,
    DANGEROUS_PHRASES,
    AuditSink,
    PromptSecurityDecision,
    PromptSecurityRequest,
    build_audit_event,
    mask_sensitive_values,
)


class PromptSecurityService:
    def __init__(self, audit_sink: AuditSink) -> None:
        self._audit_sink = audit_sink

    def review(self, request: PromptSecurityRequest) -> PromptSecurityDecision:
        prompt = request.normalized_prompt()
        requested_tool = request.normalized_tool()
        sanitized_prompt = mask_sensitive_values(prompt)
        reason = self._rejection_reason(prompt, requested_tool)
        allowed = reason == "allowed"
        decision_prompt = sanitized_prompt if allowed else "[REJECTED]"
        audit_event = build_audit_event(
            allowed=allowed,
            reason=reason,
            requested_tool=requested_tool,
            sanitized_prompt=decision_prompt,
        )
        self._audit_sink.record(audit_event)
        return PromptSecurityDecision(allowed, reason, decision_prompt, audit_event)

    def _rejection_reason(self, prompt: str, requested_tool: str | None) -> str:
        lower_prompt = prompt.lower()
        if any(phrase in lower_prompt for phrase in DANGEROUS_PHRASES):
            return "dangerous_phrase_detected"
        if requested_tool is not None and requested_tool not in ALLOWED_TOOLS:
            return "tool_not_allowed"
        return "allowed"
