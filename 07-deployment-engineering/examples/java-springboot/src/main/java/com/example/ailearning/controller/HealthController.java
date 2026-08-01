package com.example.ailearning.controller;

import com.example.ailearning.application.DeploymentHealthService;
import com.example.ailearning.domain.HealthReport;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    private final DeploymentHealthService deploymentHealthService;

    public HealthController(DeploymentHealthService deploymentHealthService) {
        this.deploymentHealthService = deploymentHealthService;
    }

    @GetMapping("/health")
    public HealthReport health() {
        return deploymentHealthService.healthReport();
    }
}
