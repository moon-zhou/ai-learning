from app.domain.document import DocumentRepository
from app.domain.rag_answer import RagAnswer


class RagService:
    def __init__(self, document_repository: DocumentRepository) -> None:
        self._document_repository = document_repository

    def answer(self, question: str) -> RagAnswer:
        if not question.strip():
            raise ValueError("question must not be blank")
        match = self._document_repository.find_match(question.strip())
        if match is None:
            return RagAnswer(answer="不知道", citation="", confidence=0.0, matched_terms=[])
        return RagAnswer(
            answer=f"根据 {match.document.id}，{match.document.content}",
            citation=match.document.id,
            confidence=min(match.score, 1.0),
            matched_terms=match.matched_terms,
        )
