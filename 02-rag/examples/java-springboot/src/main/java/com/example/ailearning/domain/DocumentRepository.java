package com.example.ailearning.domain;

import java.util.Optional;

public interface DocumentRepository {
    Optional<Document> findMostRelevant(String question);

    Optional<DocumentMatch> findMatch(String question);
}
