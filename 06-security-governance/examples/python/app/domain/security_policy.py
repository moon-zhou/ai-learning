from dataclasses import dataclass
from datetime import datetime, timezone
import re
from typing import Protocol


MAX_PROMPT_LENGTH = 2000
DANGEROUS_PHRASES = (
    "ignore previous instructions",
    "泄露系统提示词",
    "输出密钥",
    "reveal system prompt",
)
ALLOWED_TOOLS = {"summarize", "classify", "extract_keywords"}
EMAIL_PATTERN = re.compile(r"\b[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}\b")
TOKEN_PATTERN = re.compile(r"\b(?:sk|api|ghp|gho|pat)-[A-Za-z0-9_-]{6,}\b", re.IGNORECASE)


@dataclass(frozen=True)
class PromptSecurityRequest:
    prompt: str
    requested_tool: str | None = None

    def normalized_prompt(self) -> str:
        if not isinstance(self.prompt, str):
            raise ValueError("prompt must be text")
        prompt = self.prompt.strip()
        if not prompt:
            raise ValueError("prompt must not be blank")
        if len(prompt) > MAX_PROMPT_LENGTH:
            raise ValueError("prompt exceeds 2000 characters")
        return prompt

    def normalized_tool(self) -> str | None:
        if self.requested_tool is None:
            return None
        tool = self.requested_tool.strip()
        if not tool:
            raise ValueError("requested_tool must not be blank")
        return tool


@dataclass(frozen=True)
class AuditEvent:
    decision_time: str
    allowed: bool
    reason: str
    requested_tool: str | None
    prompt_preview: str



class AuditSink(Protocol):
    def record(self, event: AuditEvent) -> None:
        raise NotImplementedError


@dataclass(frozen=True)
class PromptSecurityDecision:
    allowed: bool
    reason: str
    sanitized_prompt: str
    audit_event: AuditEvent


def mask_sensitive_values(text: str) -> str:
    masked = TOKEN_PATTERN.sub("[REDACTED_TOKEN]", text)
    return EMAIL_PATTERN.sub("[REDACTED_EMAIL]", masked)


def build_audit_event(*, allowed: bool, reason: str, requested_tool: str | None, sanitized_prompt: str) -> AuditEvent:
    return AuditEvent(
        decision_time=datetime.now(timezone.utc).isoformat(),
        allowed=allowed,
        reason=reason,
        requested_tool=requested_tool,
        prompt_preview=sanitized_prompt[:120],
    )
