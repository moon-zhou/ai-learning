from dataclasses import dataclass
from typing import Protocol


@dataclass(frozen=True)
class Document:
    id: str
    content: str


class DocumentRepository(Protocol):
    def find_most_relevant(self, question: str) -> Document | None:
        raise NotImplementedError

    def find_match(self, question: str) -> "DocumentMatch | None":
        raise NotImplementedError


@dataclass(frozen=True)
class DocumentMatch:
    document: Document
    matched_terms: list[str]
    score: float
