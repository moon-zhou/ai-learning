from dataclasses import dataclass
from typing import Any


@dataclass(frozen=True)
class SummaryRequest:
    text: str

    def normalized_text(self) -> str:
        if not self.text.strip():
            raise ValueError("text must not be blank")
        return self.text.strip()


@dataclass(frozen=True)
class SummaryPromptPackage:
    name: str
    system_prompt: str
    user_prompt: str
    output_schema: dict[str, Any]
    guardrails: list[str]
