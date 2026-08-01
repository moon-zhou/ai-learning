from __future__ import annotations

from dataclasses import dataclass
from typing import Protocol


@dataclass(frozen=True)
class EvaluationSample:
    id: str
    question: str
    expected_answer: str

    def __post_init__(self) -> None:
        _require_text(self.id, "id")
        _require_text(self.question, "question")
        _require_text(self.expected_answer, "expected_answer")


@dataclass(frozen=True)
class MatchResult:
    passed: bool
    reason: str


@dataclass(frozen=True)
class EvaluationDetail:
    sample_id: str
    question: str
    expected_answer: str
    actual_answer: str
    passed: bool
    reason: str


@dataclass(frozen=True)
class EvaluationReport:
    total: int
    passed: int
    failures: list[EvaluationDetail]
    pass_rate: float
    details: list[EvaluationDetail]


class TargetAnswerer(Protocol):
    def answer(self, question: str) -> str:
        """Return a deterministic answer for one evaluation question."""


class AnswerMatcher(Protocol):
    def match(self, expected_answer: str, actual_answer: str) -> MatchResult:
        """Compare expected and actual answer text."""


class ContainsTextMatcher:
    def match(self, expected_answer: str, actual_answer: str) -> MatchResult:
        expected = _require_text(expected_answer, "expected_answer")
        actual = _require_text(actual_answer, "actual_answer")
        if expected in actual:
            return MatchResult(True, "expected text found")
        return MatchResult(False, f"expected text not found: {expected}")


def _require_text(value: str, field_name: str) -> str:
    if value is None or not value.strip():
        raise ValueError(f"{field_name} must not be blank")
    return value.strip()
