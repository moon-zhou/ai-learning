package com.example.ailearning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ailearning.application.ObservedStepRunnerService;
import com.example.ailearning.domain.StepStatus;
import com.example.ailearning.infrastructure.MemoryObservationRecorder;
import com.example.ailearning.infrastructure.SequenceObservationClock;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ObservedStepRunnerServiceTest {
    @Test
    void recordsSuccessWithoutSensitivePayload() {
        MemoryObservationRecorder recorder = new MemoryObservationRecorder();
        ObservedStepRunnerService service = new ObservedStepRunnerService(
                recorder,
                new SequenceObservationClock(List.of(1_000_000_000L, 1_125_000_000L))
        );

        String result = service.run("trace-1", "generate", Map.of(
                "model", "deterministic",
                "prompt", "secret prompt"
        ), () -> "answer");

        assertThat(result).isEqualTo("answer");
        var observation = recorder.observations().get(0);
        assertThat(observation.traceId()).isEqualTo("trace-1");
        assertThat(observation.status()).isEqualTo(StepStatus.SUCCESS);
        assertThat(observation.latencyMs()).isEqualTo(125L);
        assertThat(observation.metadata()).containsExactly(Map.entry("model", "deterministic"));
        assertThat(observation.errorMessage()).isEmpty();
    }

    @Test
    void recordsFailureAndReraises() {
        MemoryObservationRecorder recorder = new MemoryObservationRecorder();
        ObservedStepRunnerService service = new ObservedStepRunnerService(
                recorder,
                new SequenceObservationClock(List.of(2_000_000_000L, 2_050_000_000L))
        );

        assertThatThrownBy(() -> service.run("trace-2", "generate", Map.of("token", "secret"), () -> {
            throw new IllegalArgumentException("model rejected request");
        }))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("model rejected request");

        var observation = recorder.observations().get(0);
        assertThat(observation.status()).isEqualTo(StepStatus.FAILED);
        assertThat(observation.latencyMs()).isEqualTo(50L);
        assertThat(observation.metadata()).isEmpty();
        assertThat(observation.errorMessage()).contains("model rejected request");
    }
}
