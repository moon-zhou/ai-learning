package com.example.ailearning.domain;

import java.util.Map;

public interface DependencyStatusProvider {
    Map<String, DependencyStatus> check();
}
