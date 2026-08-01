package com.example.ailearning.application;

import com.example.ailearning.domain.Observation;
import com.example.ailearning.domain.ObservationClock;
import com.example.ailearning.domain.ObservationRecorder;
import com.example.ailearning.domain.StepStatus;
import java.time.Duration;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ObservedStepRunnerService {
    private static final Set<String> SENSITIVE_KEY_MARKERS = Set.of(
            "prompt", "payload", "token", "secret", "password", "key", "input", "output"
    );

    private final ObservationRecorder observationRecorder;
    private final ObservationClock observationClock;

    public ObservedStepRunnerService(ObservationRecorder observationRecorder, ObservationClock observationClock) {
        this.observationRecorder = observationRecorder;
        this.observationClock = observationClock;
    }

    public <T> T run(String traceId, String stepName, Map<String, String> metadata, Supplier<T> operation) {
        Long start = observationClock.nanoTime();
        Map<String, String> safeMetadata = sanitizeMetadata(metadata);
        try {
            T result = operation.get();
            observationRecorder.record(new Observation(
                    traceId,
                    stepName,
                    StepStatus.SUCCESS,
                    elapsedMillis(start),
                    safeMetadata,
                    Optional.empty()
            ));
            return result;
        } catch (RuntimeException runtimeException) {
            observationRecorder.record(new Observation(
                    traceId,
                    stepName,
                    StepStatus.FAILED,
                    elapsedMillis(start),
                    safeMetadata,
                    Optional.ofNullable(runtimeException.getMessage())
            ));
            throw runtimeException;
        }
    }

    private Long elapsedMillis(Long start) {
        return Duration.ofNanos(observationClock.nanoTime() - start).toMillis();
    }

    private Map<String, String> sanitizeMetadata(Map<String, String> metadata) {
        if (metadata == null || metadata.isEmpty()) {
            return Map.of();
        }
        return metadata.entrySet().stream()
                .filter(entry -> entry.getKey() != null)
                .filter(entry -> SENSITIVE_KEY_MARKERS.stream()
                        .noneMatch(marker -> entry.getKey().toLowerCase().contains(marker)))
                .collect(Collectors.toUnmodifiableMap(Map.Entry::getKey, Map.Entry::getValue));
    }
}
