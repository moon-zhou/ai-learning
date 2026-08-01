import unittest

from app.application.travel_agent_service import TravelAgentService
from app.infrastructure.weather_tool import StaticWeatherTool


class TravelAgentServiceTest(unittest.TestCase):
    def test_runs_plan_tool_and_result(self) -> None:
        service = TravelAgentService(StaticWeatherTool())

        result = service.recommend(city="上海")

        self.assertEqual(["理解目标", "查询天气", "生成出行建议"], result.plan)
        self.assertEqual("weather", result.trace[0].tool)
        self.assertIn("上海", result.final_answer)

    def test_rejects_blank_city(self) -> None:
        service = TravelAgentService(StaticWeatherTool())

        with self.assertRaises(ValueError):
            service.recommend(city=" ")

    def test_retries_tool_once_and_records_failed_trace(self) -> None:
        service = TravelAgentService(FlakyWeatherTool())

        result = service.recommend(city="北京")

        self.assertEqual("failed", result.trace[0].status)
        self.assertEqual("success", result.trace[1].status)
        self.assertEqual(2, result.trace[1].attempt)
        self.assertIn("北京", result.final_answer)


class FlakyWeatherTool:
    def __init__(self) -> None:
        self._attempts = 0

    def query(self, city: str) -> str:
        self._attempts += 1
        if self._attempts == 1:
            raise RuntimeError("temporary weather error")
        return f"{city}: 多云，24℃"


if __name__ == "__main__":
    unittest.main()
