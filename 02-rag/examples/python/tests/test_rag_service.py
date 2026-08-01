import unittest

from app.application.rag_service import RagService
from app.domain.document import Document
from app.infrastructure.memory_document_repository import MemoryDocumentRepository


class RagServiceTest(unittest.TestCase):
    def test_answers_with_citation_when_document_matches(self) -> None:
        repository = MemoryDocumentRepository(
            [
                Document(id="rag.md", content="RAG 要求答案具备可追溯引用。"),
                Document(id="eval.md", content="Eval 用来衡量质量和成本。"),
            ]
        )
        service = RagService(repository)

        result = service.answer("RAG")

        self.assertEqual("rag.md", result.citation)
        self.assertIn("可追溯引用", result.answer)

    def test_returns_unknown_when_no_document_matches(self) -> None:
        service = RagService(MemoryDocumentRepository([]))

        result = service.answer("不存在的问题")

        self.assertEqual("不知道", result.answer)
        self.assertEqual("", result.citation)
        self.assertEqual(0.0, result.confidence)

    def test_prefers_document_with_more_matched_terms(self) -> None:
        repository = MemoryDocumentRepository(
            [
                Document(id="general.md", content="RAG 用于问答。"),
                Document(id="detail.md", content="RAG 问答需要检索、引用和评测。"),
            ]
        )
        service = RagService(repository)

        result = service.answer("RAG 问答 引用 评测")

        self.assertEqual("detail.md", result.citation)
        self.assertGreater(result.confidence, 0.5)
        self.assertIn("引用", result.matched_terms)


if __name__ == "__main__":
    unittest.main()
