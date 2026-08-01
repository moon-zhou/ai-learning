package com.example.ailearning.domain;

import java.util.Optional;

public interface FaqRepository {
    Optional<FaqEntry> findMatch(String question);
}
