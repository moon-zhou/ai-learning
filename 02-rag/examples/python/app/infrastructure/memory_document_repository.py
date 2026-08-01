from app.domain.document import Document, DocumentMatch


class MemoryDocumentRepository:
    def __init__(self, documents: list[Document]) -> None:
        self._documents = documents

    def find_most_relevant(self, question: str) -> Document | None:
        match = self.find_match(question)
        return match.document if match is not None else None

    def find_match(self, question: str) -> DocumentMatch | None:
        keywords = question.split()
        best_match: DocumentMatch | None = None
        for document in self._documents:
            matched_terms = [keyword for keyword in keywords if keyword in document.content]
            if question in document.content and question not in matched_terms:
                matched_terms.append(question)
            if not matched_terms:
                continue
            score = len(matched_terms) / max(len(keywords), 1)
            match = DocumentMatch(document=document, matched_terms=matched_terms, score=score)
            if best_match is None or match.score > best_match.score:
                best_match = match
        return best_match
