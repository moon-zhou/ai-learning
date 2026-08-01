package com.example.ailearning.domain;

public record ToolTrace(String tool, String input, String output, String status, Integer attempt) {
}
