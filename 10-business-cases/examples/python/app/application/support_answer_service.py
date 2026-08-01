from app.domain.support import FaqRepository, SupportAnswer


class SupportAnswerService:
    def __init__(self, faq_repository: FaqRepository) -> None:
        self._faq_repository = faq_repository

    def answer(self, question: str) -> SupportAnswer:
        if question is None or not question.strip():
            raise ValueError("question must not be blank")
        normalized_question = question.strip()
        match = self._faq_repository.find_match(normalized_question)
        if match is None:
            return SupportAnswer(
                status="escalated",
                answer="暂未找到相关知识，请转人工。",
                citation="",
                confidence=0.0,
            )
        return SupportAnswer(
            status="answered",
            answer=match.answer,
            citation=match.id,
            confidence=0.9,
        )
