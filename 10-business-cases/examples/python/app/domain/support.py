from dataclasses import dataclass
from typing import Protocol


@dataclass(frozen=True)
class FaqEntry:
    id: str
    keyword: str
    answer: str


@dataclass(frozen=True)
class SupportAnswer:
    status: str
    answer: str
    citation: str
    confidence: float


class FaqRepository(Protocol):
    def find_match(self, question: str) -> FaqEntry | None:
        """Return the best FAQ entry for a customer question."""
