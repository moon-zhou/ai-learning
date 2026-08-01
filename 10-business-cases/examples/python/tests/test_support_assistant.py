import unittest

from app.application.support_answer_service import SupportAnswerService
from app.infrastructure.memory_faq_repository import MemoryFaqRepository


class SupportAnswerServiceTest(unittest.TestCase):
    def test_answers_faq_hit_with_citation_and_confidence(self) -> None:
        service = SupportAnswerService(MemoryFaqRepository.default())

        result = service.answer("如何申请退款？")

        self.assertEqual("answered", result.status)
        self.assertIn("7 天内", result.answer)
        self.assertEqual("FAQ-REFUND", result.citation)
        self.assertGreaterEqual(result.confidence, 0.85)

    def test_escalates_when_no_faq_matches(self) -> None:
        service = SupportAnswerService(MemoryFaqRepository.default())

        result = service.answer("能否帮我修改收货地址？")

        self.assertEqual("escalated", result.status)
        self.assertIn("转人工", result.answer)
        self.assertEqual("", result.citation)
        self.assertEqual(0.0, result.confidence)

    def test_rejects_blank_question(self) -> None:
        service = SupportAnswerService(MemoryFaqRepository.default())

        with self.assertRaisesRegex(ValueError, "question must not be blank"):
            service.answer(" ")


if __name__ == "__main__":
    unittest.main()
