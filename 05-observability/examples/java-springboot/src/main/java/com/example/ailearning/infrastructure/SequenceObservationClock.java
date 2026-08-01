package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.ObservationClock;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public class SequenceObservationClock implements ObservationClock {
    private final Queue<Long> timestamps;
    private final Long fallbackTimestamp;

    public SequenceObservationClock(List<Long> timestamps) {
        if (timestamps == null || timestamps.isEmpty()) {
            throw new IllegalArgumentException("timestamps must not be empty");
        }
        this.timestamps = new ArrayDeque<>(timestamps);
        this.fallbackTimestamp = timestamps.get(timestamps.size() - 1);
    }

    @Override
    public Long nanoTime() {
        Long timestamp = timestamps.poll();
        return timestamp == null ? fallbackTimestamp : timestamp;
    }
}
