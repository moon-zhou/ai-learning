package com.example.ailearning.domain;

import java.math.BigDecimal;
import java.util.List;

public record RagAnswer(String answer, String citation, BigDecimal confidence, List<String> matchedTerms) {
}
