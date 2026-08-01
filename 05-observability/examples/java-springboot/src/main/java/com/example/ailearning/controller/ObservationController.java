package com.example.ailearning.controller;

import com.example.ailearning.application.ObservedStepRunnerService;
import com.example.ailearning.domain.Observation;
import com.example.ailearning.infrastructure.MemoryObservationRecorder;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ObservationController {
    private final ObservedStepRunnerService observedStepRunnerService;
    private final MemoryObservationRecorder observationRecorder;

    public ObservationController(
            ObservedStepRunnerService observedStepRunnerService,
            MemoryObservationRecorder observationRecorder
    ) {
        this.observedStepRunnerService = observedStepRunnerService;
        this.observationRecorder = observationRecorder;
    }

    @GetMapping("/observe")
    public List<Observation> observe() {
        observedStepRunnerService.run(
                "trace-demo-1",
                "generate",
                Map.of("model", "deterministic", "prompt", "not-recorded"),
                () -> "ok"
        );
        return observationRecorder.observations();
    }
}
