from dataclasses import dataclass
from typing import Protocol


@dataclass(frozen=True)
class ToolTrace:
    tool: str
    input: str
    output: str
    status: str = "success"
    attempt: int = 1


@dataclass(frozen=True)
class AgentResult:
    plan: list[str]
    trace: list[ToolTrace]
    final_answer: str


class WeatherTool(Protocol):
    def query(self, city: str) -> str:
        raise NotImplementedError
