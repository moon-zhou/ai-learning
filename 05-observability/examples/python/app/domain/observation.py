from __future__ import annotations

from collections.abc import Callable
from dataclasses import dataclass
from enum import Enum
from typing import Protocol, TypeVar

T = TypeVar("T")


class StepStatus(str, Enum):
    SUCCESS = "success"
    FAILED = "failed"


@dataclass(frozen=True)
class Observation:
    trace_id: str
    step_name: str
    status: StepStatus
    latency_ms: int
    metadata: dict[str, str]
    error_message: str | None = None

    def __post_init__(self) -> None:
        _require_text(self.trace_id, "trace_id")
        _require_text(self.step_name, "step_name")
        if self.latency_ms < 0:
            raise ValueError("latency_ms must not be negative")


class ObservationRecorder(Protocol):
    def record(self, observation: Observation) -> None:
        """Persist or emit one observation."""


class ObservationClock(Protocol):
    def now(self) -> float:
        """Return a monotonic timestamp in seconds."""


ObservedOperation = Callable[[], T]


def _require_text(value: str, field_name: str) -> str:
    if value is None or not value.strip():
        raise ValueError(f"{field_name} must not be blank")
    return value.strip()
