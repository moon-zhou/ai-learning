package com.example.ailearning.domain;

import java.math.BigDecimal;
import java.util.List;

public record DocumentMatch(Document document, List<String> matchedTerms, BigDecimal score) {
}
