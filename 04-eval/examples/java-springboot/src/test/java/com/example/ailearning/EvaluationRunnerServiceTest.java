package com.example.ailearning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ailearning.application.EvaluationRunnerService;
import com.example.ailearning.domain.EvaluationSample;
import com.example.ailearning.infrastructure.DeterministicAnswerer;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class EvaluationRunnerServiceTest {
    private final EvaluationRunnerService service = new EvaluationRunnerService(new DeterministicAnswerer());

    @Test
    void aggregatesPassedFailedSamplesAndReasons() {
        var report = service.run(List.of(
                new EvaluationSample("rag", "RAG 是什么", "引用"),
                new EvaluationSample("unknown", "向量数据库是什么", "引用")
        ));

        assertThat(report.total()).isEqualTo(2);
        assertThat(report.passed()).isEqualTo(1);
        assertThat(report.failures()).hasSize(1);
        assertThat(report.passRate()).isEqualByComparingTo(new BigDecimal("0.50"));
        assertThat(report.details().get(0).passed()).isTrue();
        assertThat(report.details().get(1).reason()).contains("expected text not found");
    }

    @Test
    void rejectsBlankInput() {
        assertThatThrownBy(() -> service.run(List.of(new EvaluationSample("bad", " ", "引用"))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("question must not be blank");
    }
}
