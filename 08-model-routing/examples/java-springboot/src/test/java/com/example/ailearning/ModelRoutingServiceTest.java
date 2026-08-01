package com.example.ailearning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ailearning.application.ModelRoutingService;
import com.example.ailearning.domain.ModelCatalog;
import com.example.ailearning.domain.RouteDecision;
import com.example.ailearning.domain.RouteRequest;
import org.junit.jupiter.api.Test;

class ModelRoutingServiceTest {
    @Test
    void shouldRouteShortClassificationToSmallModel() {
        ModelRoutingService service = new ModelRoutingService(ModelCatalog.defaults());

        RouteDecision decision = service.route(new RouteRequest("classify", "判断这句话的情绪", "low"));

        assertThat(decision.model()).isEqualTo("small-model");
        assertThat(decision.costTier()).isEqualTo("low");
        assertThat(decision.fallbackModel()).isEqualTo("large-model");
        assertThat(decision.complexityScore()).isLessThan(40);
        assertThat(decision.reasons()).contains("short classification task");
    }

    @Test
    void shouldRouteHighRiskLongRequestToLargeModelWithFallback() {
        ModelRoutingService service = new ModelRoutingService(ModelCatalog.defaults());
        String text = "请分析合同中的付款、违约和隐私风险。".repeat(80);

        RouteDecision decision = service.route(new RouteRequest("analysis", text, "high"));

        assertThat(decision.model()).isEqualTo("large-model");
        assertThat(decision.costTier()).isEqualTo("high");
        assertThat(decision.fallbackModel()).isEqualTo("small-model");
        assertThat(decision.complexityScore()).isGreaterThanOrEqualTo(70);
        assertThat(decision.reasons()).contains("high risk requires stronger reasoning");
    }

    @Test
    void shouldRejectBlankText() {
        ModelRoutingService service = new ModelRoutingService(ModelCatalog.defaults());

        assertThatThrownBy(() -> service.route(new RouteRequest("classify", " ", "low")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("text must not be blank");
    }
}
