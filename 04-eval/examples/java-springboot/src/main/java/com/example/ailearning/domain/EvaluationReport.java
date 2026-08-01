package com.example.ailearning.domain;

import java.math.BigDecimal;
import java.util.List;

/** Aggregated evaluation report with summary metrics and sample details. */
public record EvaluationReport(
        Integer total,
        Integer passed,
        List<EvaluationDetail> failures,
        BigDecimal passRate,
        List<EvaluationDetail> details
) {
    public EvaluationReport {
        failures = List.copyOf(failures);
        details = List.copyOf(details);
    }
}
