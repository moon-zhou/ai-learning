package com.example.ailearning.application;

import com.example.ailearning.domain.AnswerMatcher;
import com.example.ailearning.domain.EvaluationDetail;
import com.example.ailearning.domain.EvaluationReport;
import com.example.ailearning.domain.EvaluationSample;
import com.example.ailearning.domain.MatchResult;
import com.example.ailearning.domain.TargetAnswerer;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class EvaluationRunnerService {
    private final TargetAnswerer targetAnswerer;
    private final AnswerMatcher answerMatcher;

    public EvaluationRunnerService(TargetAnswerer targetAnswerer) {
        this(targetAnswerer, new com.example.ailearning.domain.ContainsTextMatcher());
    }

    public EvaluationRunnerService(TargetAnswerer targetAnswerer, AnswerMatcher answerMatcher) {
        this.targetAnswerer = targetAnswerer;
        this.answerMatcher = answerMatcher;
    }

    public EvaluationReport run(List<EvaluationSample> samples) {
        if (samples == null || samples.isEmpty()) {
            throw new IllegalArgumentException("samples must not be empty");
        }
        List<EvaluationDetail> details = new ArrayList<>();
        for (EvaluationSample sample : samples) {
            String actualAnswer = targetAnswerer.answer(sample.question());
            MatchResult match = answerMatcher.match(sample.expectedAnswer(), actualAnswer);
            details.add(new EvaluationDetail(
                    sample.id(),
                    sample.question(),
                    sample.expectedAnswer(),
                    actualAnswer,
                    match.passed(),
                    match.reason()
            ));
        }
        List<EvaluationDetail> failures = details.stream()
                .filter(detail -> !detail.passed())
                .toList();
        Integer passed = details.size() - failures.size();
        BigDecimal passRate = BigDecimal.valueOf(passed)
                .divide(BigDecimal.valueOf(details.size()), 2, RoundingMode.HALF_UP);
        return new EvaluationReport(details.size(), passed, failures, passRate, details);
    }
}
