package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.WeatherTool;
import org.springframework.stereotype.Component;

@Component
public class StaticWeatherTool implements WeatherTool {
    @Override
    public String query(String city) {
        return city + ": 晴，26℃";
    }
}
