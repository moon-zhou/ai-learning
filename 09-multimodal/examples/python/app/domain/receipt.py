from dataclasses import dataclass
from typing import Protocol


@dataclass(frozen=True)
class Receipt:
    merchant: str
    date: str
    amount: str
    currency: str = "CNY"


@dataclass(frozen=True)
class ReceiptParseResult:
    receipt: Receipt
    valid: bool
    confidence: float
    missing_fields: list[str]


class ReceiptParser(Protocol):
    def parse_fields(self, ocr_text: str) -> dict[str, str]:
        """Extract raw key-value fields from OCR text."""
