package com.example.ailearning.domain;

/** Monotonic clock abstraction for deterministic latency tests. */
public interface ObservationClock {
    Long nanoTime();
}
