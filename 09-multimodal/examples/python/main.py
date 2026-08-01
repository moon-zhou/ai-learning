from app.application.receipt_service import ReceiptService
from app.infrastructure.key_value_receipt_parser import KeyValueReceiptParser


if __name__ == "__main__":
    service = ReceiptService(KeyValueReceiptParser())
    result = service.parse("merchant: Coffee Shop\ndate: 2026-07-31\namount: 28.50\ncurrency: cny")
    print(result)
