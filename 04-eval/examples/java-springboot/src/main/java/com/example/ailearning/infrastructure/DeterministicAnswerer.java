package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.TargetAnswerer;

/** In-memory deterministic answerer used to make course tests repeatable. */
public class DeterministicAnswerer implements TargetAnswerer {
    @Override
    public String answer(String question) {
        if (question == null || question.isBlank()) {
            throw new IllegalArgumentException("question must not be blank");
        }
        String normalizedQuestion = question.trim();
        if (normalizedQuestion.contains("RAG")) {
            return "RAG 通过检索补充上下文，并要求答案包含可追溯引用。";
        }
        if (normalizedQuestion.contains("Eval") || normalizedQuestion.contains("评测")) {
            return "Eval 使用样本、评分规则和聚合报告持续衡量 AI 应用质量。";
        }
        return "不知道";
    }
}
