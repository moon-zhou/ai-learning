package com.example.ailearning.application;

import com.example.ailearning.domain.ModelCatalog;
import com.example.ailearning.domain.ModelProfile;
import com.example.ailearning.domain.RouteDecision;
import com.example.ailearning.domain.RouteRequest;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ModelRoutingService {
    private final ModelCatalog catalog;

    public ModelRoutingService(ModelCatalog catalog) {
        this.catalog = catalog;
    }

    public RouteDecision route(RouteRequest request) {
        String taskType = normalizeRequired(request.taskType(), "taskType").toLowerCase();
        String text = normalizeRequired(request.text(), "text");
        String riskLevel = request.riskLevel() == null || request.riskLevel().isBlank()
                ? "low"
                : request.riskLevel().trim().toLowerCase();

        Complexity complexity = calculateComplexity(taskType, text, riskLevel);
        ModelProfile selected = complexity.score() <= catalog.smallModel().maxComplexity()
                ? catalog.smallModel()
                : catalog.largeModel();
        ModelProfile fallback = selected.equals(catalog.smallModel()) ? catalog.largeModel() : catalog.smallModel();
        return new RouteDecision(
                selected.name(),
                fallback.name(),
                selected.costTier(),
                complexity.score(),
                complexity.reasons()
        );
    }

    private Complexity calculateComplexity(String taskType, String text, String riskLevel) {
        int score = Math.min(text.length() / 20, 50);
        List<String> reasons = new ArrayList<>();
        if ("classify".equals(taskType) && text.length() < 500 && "low".equals(riskLevel)) {
            reasons.add("short classification task");
            score += 5;
        } else if (List.of("analysis", "reasoning", "compare").contains(taskType)) {
            reasons.add("analysis task needs deeper reasoning");
            score += 25;
        } else {
            reasons.add("general task complexity");
            score += 15;
        }
        if (text.length() >= 500) {
            reasons.add("long input increases context load");
            score += 20;
        }
        if ("high".equals(riskLevel)) {
            reasons.add("high risk requires stronger reasoning");
            score += 30;
        } else if ("medium".equals(riskLevel)) {
            reasons.add("medium risk increases review need");
            score += 15;
        }
        return new Complexity(Math.min(score, 100), List.copyOf(reasons));
    }

    private String normalizeRequired(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " must not be blank");
        }
        return value.trim();
    }

    private record Complexity(int score, List<String> reasons) {
    }
}
