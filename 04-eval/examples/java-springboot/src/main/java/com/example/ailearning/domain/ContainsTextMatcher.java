package com.example.ailearning.domain;

/** Matcher that passes when the expected text appears in the actual answer. */
public class ContainsTextMatcher implements AnswerMatcher {
    @Override
    public MatchResult match(String expectedAnswer, String actualAnswer) {
        String expected = requireText(expectedAnswer, "expectedAnswer");
        String actual = requireText(actualAnswer, "actualAnswer");
        if (actual.contains(expected)) {
            return new MatchResult(Boolean.TRUE, "expected text found");
        }
        return new MatchResult(Boolean.FALSE, "expected text not found: " + expected);
    }

    private String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value.trim();
    }
}
