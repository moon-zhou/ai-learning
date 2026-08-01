package com.example.ailearning.domain;

import java.util.List;

public record RouteDecision(
        String model,
        String fallbackModel,
        String costTier,
        int complexityScore,
        List<String> reasons
) {
}
