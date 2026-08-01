package com.example.ailearning.application;

import com.example.ailearning.domain.DependencyStatus;
import com.example.ailearning.domain.DependencyStatusProvider;
import com.example.ailearning.domain.HealthReport;
import com.example.ailearning.domain.RuntimeConfig;
import com.example.ailearning.domain.RuntimeConfigProvider;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class DeploymentHealthService {
    private final RuntimeConfigProvider runtimeConfigProvider;
    private final DependencyStatusProvider dependencyStatusProvider;

    public DeploymentHealthService(RuntimeConfigProvider runtimeConfigProvider, DependencyStatusProvider dependencyStatusProvider) {
        this.runtimeConfigProvider = runtimeConfigProvider;
        this.dependencyStatusProvider = dependencyStatusProvider;
    }

    public HealthReport healthReport() {
        RuntimeConfig config = runtimeConfigProvider.load();
        Map<String, DependencyStatus> dependencies = dependencyStatusProvider.check();
        String status = dependencies.values().stream().allMatch(DependencyStatus::available) ? "up" : "degraded";
        return new HealthReport(status, config.safeConfig(), dependencies);
    }
}
