package com.example.ailearning.domain;

import java.util.List;

public record AgentResult(List<String> plan, List<ToolTrace> trace, String finalAnswer) {
}
