from app.domain.agent import AgentResult, ToolTrace, WeatherTool


class TravelAgentService:
    def __init__(self, weather_tool: WeatherTool, max_attempts: int = 2) -> None:
        self._weather_tool = weather_tool
        self._max_attempts = max_attempts

    def recommend(self, city: str) -> AgentResult:
        if not city.strip():
            raise ValueError("city must not be blank")
        normalized_city = city.strip()
        trace: list[ToolTrace] = []
        weather = ""
        for attempt in range(1, self._max_attempts + 1):
            try:
                weather = self._weather_tool.query(normalized_city)
                trace.append(
                    ToolTrace(
                        tool="weather",
                        input=normalized_city,
                        output=weather,
                        status="success",
                        attempt=attempt,
                    )
                )
                break
            except RuntimeError as exc:
                trace.append(
                    ToolTrace(
                        tool="weather",
                        input=normalized_city,
                        output=str(exc),
                        status="failed",
                        attempt=attempt,
                    )
                )
                if attempt == self._max_attempts:
                    raise
        return AgentResult(
            plan=["理解目标", "查询天气", "生成出行建议"],
            trace=trace,
            final_answer=f"{weather}，适合步行出行。",
        )
