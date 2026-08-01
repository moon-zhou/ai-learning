package com.example.ailearning.application;

import com.example.ailearning.domain.Document;
import com.example.ailearning.domain.DocumentRepository;
import com.example.ailearning.domain.RagAnswer;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class RagService {
    private final DocumentRepository documentRepository;

    public RagService(DocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public RagAnswer answer(String question) {
        if (question == null || question.isBlank()) {
            throw new IllegalArgumentException("question must not be blank");
        }
        return documentRepository.findMatch(question.trim())
                .map(match -> new RagAnswer(
                        "根据 " + match.document().id() + "，" + match.document().content(),
                        match.document().id(),
                        match.score().min(BigDecimal.ONE),
                        match.matchedTerms()
                ))
                .orElseGet(() -> new RagAnswer("不知道", "", BigDecimal.ZERO, List.of()));
    }
}
