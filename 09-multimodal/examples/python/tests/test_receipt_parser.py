import unittest

from app.application.receipt_service import ReceiptService
from app.infrastructure.key_value_receipt_parser import KeyValueReceiptParser


class ReceiptServiceTest(unittest.TestCase):
    def test_parses_valid_receipt_with_normalized_fields(self) -> None:
        service = ReceiptService(KeyValueReceiptParser())

        result = service.parse("merchant: Coffee Shop\ndate: 2026-07-31\namount: 28.50\ncurrency: cny")

        self.assertEqual("Coffee Shop", result.receipt.merchant)
        self.assertEqual("2026-07-31", result.receipt.date)
        self.assertEqual("28.50", result.receipt.amount)
        self.assertEqual("CNY", result.receipt.currency)
        self.assertTrue(result.valid)
        self.assertGreaterEqual(result.confidence, 0.9)

    def test_rejects_missing_required_amount(self) -> None:
        service = ReceiptService(KeyValueReceiptParser())

        with self.assertRaisesRegex(ValueError, "missing required receipt fields: amount"):
            service.parse("merchant: Coffee Shop\ndate: 2026-07-31")


if __name__ == "__main__":
    unittest.main()
