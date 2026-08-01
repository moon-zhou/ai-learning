from app.application.travel_agent_service import TravelAgentService
from app.infrastructure.weather_tool import StaticWeatherTool


if __name__ == "__main__":
    service = TravelAgentService(StaticWeatherTool())
    print(service.recommend("上海"))
