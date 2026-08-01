package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.Document;
import com.example.ailearning.domain.DocumentMatch;
import com.example.ailearning.domain.DocumentRepository;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;

@Repository
public class MemoryDocumentRepository implements DocumentRepository {
    private final List<Document> documents;

    public MemoryDocumentRepository() {
        this(List.of(
                new Document("rag.md", "RAG 通过检索增强生成，要求答案可追溯引用。"),
                new Document("eval.md", "Eval 用于衡量正确率、延迟、稳定性和成本。")
        ));
    }

    public MemoryDocumentRepository(List<Document> documents) {
        this.documents = List.copyOf(documents);
    }

    @Override
    public Optional<Document> findMostRelevant(String question) {
        return findMatch(question).map(DocumentMatch::document);
    }

    @Override
    public Optional<DocumentMatch> findMatch(String question) {
        List<String> keywords = Arrays.stream(question.split("\\s+"))
                .filter(keyword -> !keyword.isBlank())
                .toList();
        return documents.stream()
                .map(document -> toMatch(document, keywords, question))
                .flatMap(Optional::stream)
                .max((left, right) -> left.score().compareTo(right.score()));
    }

    private Optional<DocumentMatch> toMatch(Document document, List<String> keywords, String question) {
        List<String> matchedTerms = keywords.stream()
                .filter(keyword -> document.content().contains(keyword))
                .toList();
        if (matchedTerms.isEmpty() && !document.content().contains(question)) {
            return Optional.empty();
        }
        BigDecimal score = BigDecimal.valueOf(matchedTerms.size())
                .divide(BigDecimal.valueOf(Math.max(keywords.size(), 1)), 2, RoundingMode.HALF_UP);
        return Optional.of(new DocumentMatch(document, matchedTerms, score));
    }
}
