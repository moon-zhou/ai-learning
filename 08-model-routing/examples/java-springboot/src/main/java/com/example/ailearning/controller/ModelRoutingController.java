package com.example.ailearning.controller;

import com.example.ailearning.application.ModelRoutingService;
import com.example.ailearning.domain.RouteDecision;
import com.example.ailearning.domain.RouteRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ModelRoutingController {
    private final ModelRoutingService service;

    public ModelRoutingController(ModelRoutingService service) {
        this.service = service;
    }

    @GetMapping("/route")
    RouteDecision route(@RequestParam String taskType,
                        @RequestParam String text,
                        @RequestParam(defaultValue = "low") String riskLevel) {
        return service.route(new RouteRequest(taskType, text, riskLevel));
    }
}
