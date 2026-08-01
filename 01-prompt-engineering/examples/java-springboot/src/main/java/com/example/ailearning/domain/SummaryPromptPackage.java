package com.example.ailearning.domain;

import java.util.List;
import java.util.Map;

public record SummaryPromptPackage(
        String name,
        String systemPrompt,
        String userPrompt,
        Map<String, Object> outputSchema,
        List<String> guardrails
) {
}
