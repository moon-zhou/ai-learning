package com.example.ailearning.domain;

/** Scoring abstraction for comparing expected and actual answers. */
public interface AnswerMatcher {
    MatchResult match(String expectedAnswer, String actualAnswer);
}
