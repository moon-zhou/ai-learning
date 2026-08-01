from dataclasses import dataclass


@dataclass(frozen=True)
class RagAnswer:
    answer: str
    citation: str
    confidence: float
    matched_terms: list[str]
