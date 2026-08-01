package com.example.ailearning.domain;

public record DependencyStatus(String name, boolean available) {
    public DependencyStatus {
        if (name == null || name.isBlank()) {
            throw new ConfigurationException("dependency name must not be blank");
        }
    }
}
