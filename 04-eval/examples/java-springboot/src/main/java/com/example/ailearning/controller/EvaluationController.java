package com.example.ailearning.controller;

import com.example.ailearning.application.EvaluationRunnerService;
import com.example.ailearning.domain.EvaluationReport;
import com.example.ailearning.domain.EvaluationSample;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/eval")
public class EvaluationController {
    private final EvaluationRunnerService evaluationRunnerService;

    public EvaluationController(EvaluationRunnerService evaluationRunnerService) {
        this.evaluationRunnerService = evaluationRunnerService;
    }

    @PostMapping
    public EvaluationReport evaluate(@RequestBody List<EvaluationSample> samples) {
        return evaluationRunnerService.run(samples);
    }
}
