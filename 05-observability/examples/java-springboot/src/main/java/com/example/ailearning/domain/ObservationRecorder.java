package com.example.ailearning.domain;

/** Emits or stores one AI-step observation. */
public interface ObservationRecorder {
    void record(Observation observation);
}
