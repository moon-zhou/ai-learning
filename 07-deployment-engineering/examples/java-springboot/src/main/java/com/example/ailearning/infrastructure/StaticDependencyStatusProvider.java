package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.DependencyStatus;
import com.example.ailearning.domain.DependencyStatusProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import org.springframework.stereotype.Component;

@Component
public class StaticDependencyStatusProvider implements DependencyStatusProvider {
    private final Map<String, Boolean> availability;

    public StaticDependencyStatusProvider() {
        this(Map.of("model-api", true, "vector-store", true));
    }

    public StaticDependencyStatusProvider(Map<String, Boolean> availability) {
        this.availability = availability;
    }

    @Override
    public Map<String, DependencyStatus> check() {
        Map<String, DependencyStatus> statuses = new LinkedHashMap<>();
        availability.forEach((name, available) -> statuses.put(name, new DependencyStatus(name, available)));
        return statuses;
    }
}
