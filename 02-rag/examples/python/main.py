from app.application.rag_service import RagService
from app.domain.document import Document
from app.infrastructure.memory_document_repository import MemoryDocumentRepository


if __name__ == "__main__":
    repository = MemoryDocumentRepository(
        [
            Document(id="rag.md", content="RAG 通过检索增强生成，要求答案可追溯引用。"),
            Document(id="eval.md", content="Eval 用于衡量正确率、延迟、稳定性和成本。"),
        ]
    )
    print(RagService(repository).answer("RAG"))
