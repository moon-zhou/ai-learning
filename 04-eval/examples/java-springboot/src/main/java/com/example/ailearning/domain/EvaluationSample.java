package com.example.ailearning.domain;

/** One deterministic sample used by the evaluation runner. */
public record EvaluationSample(String id, String question, String expectedAnswer) {
    public EvaluationSample {
        id = requireText(id, "id");
        question = requireText(question, "question");
        expectedAnswer = requireText(expectedAnswer, "expectedAnswer");
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value.trim();
    }
}
