package com.example.ailearning.domain;

/** Per-sample evaluation output for audits and regression comparison. */
public record EvaluationDetail(
        String sampleId,
        String question,
        String expectedAnswer,
        String actualAnswer,
        Boolean passed,
        String reason
) {
}
