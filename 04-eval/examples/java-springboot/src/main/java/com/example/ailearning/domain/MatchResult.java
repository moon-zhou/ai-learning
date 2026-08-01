package com.example.ailearning.domain;

/** Match decision and reason for one expected/actual answer pair. */
public record MatchResult(Boolean passed, String reason) {
}
