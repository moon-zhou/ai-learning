from app.application.prompt_security_service import PromptSecurityService
from app.domain.security_policy import PromptSecurityRequest
from app.infrastructure.memory_audit_sink import MemoryAuditSink


if __name__ == "__main__":
    service = PromptSecurityService(MemoryAuditSink())
    decision = service.review(PromptSecurityRequest(
        prompt="请总结公开产品说明，联系 admin@example.com 获取背景材料",
        requested_tool="summarize",
    ))
    print({
        "allowed": decision.allowed,
        "reason": decision.reason,
        "sanitized_prompt": decision.sanitized_prompt,
        "audit_reason": decision.audit_event.reason,
    })
