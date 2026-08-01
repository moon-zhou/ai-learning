package com.example.ailearning.domain;

/** Deterministic target under evaluation. */
public interface TargetAnswerer {
    String answer(String question);
}
