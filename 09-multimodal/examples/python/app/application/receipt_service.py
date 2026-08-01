from decimal import Decimal, InvalidOperation

from app.domain.receipt import Receipt, ReceiptParseResult, ReceiptParser


class ReceiptService:
    _REQUIRED_FIELDS = ("merchant", "date", "amount")

    def __init__(self, parser: ReceiptParser) -> None:
        self._parser = parser

    def parse(self, ocr_text: str) -> ReceiptParseResult:
        fields = self._parser.parse_fields(ocr_text)
        missing = [field for field in self._REQUIRED_FIELDS if not fields.get(field)]
        if missing:
            raise ValueError(f"missing required receipt fields: {', '.join(missing)}")

        amount = self._normalize_amount(fields["amount"])
        receipt = Receipt(
            merchant=fields["merchant"],
            date=fields["date"],
            amount=amount,
            currency=fields.get("currency", "CNY").upper(),
        )
        confidence = min(0.75 + len(fields) * 0.05, 0.95)
        return ReceiptParseResult(receipt=receipt, valid=True, confidence=confidence, missing_fields=[])

    @staticmethod
    def _normalize_amount(value: str) -> str:
        try:
            return f"{Decimal(value):.2f}"
        except InvalidOperation as exc:
            raise ValueError("amount must be a valid decimal") from exc
