package com.example.ailearning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.example.ailearning.application.TravelAgentService;
import com.example.ailearning.domain.AgentResult;
import com.example.ailearning.domain.WeatherTool;
import com.example.ailearning.infrastructure.StaticWeatherTool;
import org.junit.jupiter.api.Test;

class TravelAgentServiceTest {
    @Test
    void shouldRunPlanToolAndResult() {
        TravelAgentService service = new TravelAgentService(new StaticWeatherTool());

        AgentResult result = service.recommend("上海");

        assertThat(result.plan()).containsExactly("理解目标", "查询天气", "生成出行建议");
        assertThat(result.trace().get(0).tool()).isEqualTo("weather");
        assertThat(result.finalAnswer()).contains("上海");
    }

    @Test
    void shouldRejectBlankCity() {
        TravelAgentService service = new TravelAgentService(new StaticWeatherTool());

        assertThatThrownBy(() -> service.recommend(" "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void shouldRetryToolOnceAndRecordFailedTrace() {
        TravelAgentService service = new TravelAgentService(new FlakyWeatherTool());

        AgentResult result = service.recommend("北京");

        assertThat(result.trace().get(0).status()).isEqualTo("failed");
        assertThat(result.trace().get(1).status()).isEqualTo("success");
        assertThat(result.trace().get(1).attempt()).isEqualTo(2);
        assertThat(result.finalAnswer()).contains("北京");
    }

    private static class FlakyWeatherTool implements WeatherTool {
        private int attempts;

        @Override
        public String query(String city) {
            attempts++;
            if (attempts == 1) {
                throw new IllegalStateException("temporary weather error");
            }
            return city + ": 多云，24℃";
        }
    }
}
