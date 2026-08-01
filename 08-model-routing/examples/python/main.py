from app.application.model_routing_service import ModelRoutingService
from app.domain.model_route import ModelCatalog, RouteRequest


if __name__ == "__main__":
    service = ModelRoutingService(ModelCatalog.default())
    decision = service.route(RouteRequest(task_type="classify", text="判断这句话的情绪", risk_level="low"))
    print(decision)
