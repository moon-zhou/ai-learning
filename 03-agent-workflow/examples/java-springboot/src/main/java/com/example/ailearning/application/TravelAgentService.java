package com.example.ailearning.application;

import com.example.ailearning.domain.AgentResult;
import com.example.ailearning.domain.ToolTrace;
import com.example.ailearning.domain.WeatherTool;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class TravelAgentService {
    private static final int MAX_ATTEMPTS = 2;

    private final WeatherTool weatherTool;

    public TravelAgentService(WeatherTool weatherTool) {
        this.weatherTool = weatherTool;
    }

    public AgentResult recommend(String city) {
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("city must not be blank");
        }
        String normalizedCity = city.trim();
        List<ToolTrace> trace = new ArrayList<>();
        String weather = "";
        for (int attempt = 1; attempt <= MAX_ATTEMPTS; attempt++) {
            try {
                weather = weatherTool.query(normalizedCity);
                trace.add(new ToolTrace("weather", normalizedCity, weather, "success", attempt));
                break;
            } catch (IllegalStateException exception) {
                trace.add(new ToolTrace("weather", normalizedCity, exception.getMessage(), "failed", attempt));
                if (attempt == MAX_ATTEMPTS) {
                    throw exception;
                }
            }
        }
        return new AgentResult(
                List.of("理解目标", "查询天气", "生成出行建议"),
                trace,
                weather + "，适合步行出行。"
        );
    }
}
