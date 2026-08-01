import unittest

from app.application.model_routing_service import ModelRoutingService
from app.domain.model_route import ModelCatalog, RouteRequest


class ModelRoutingServiceTest(unittest.TestCase):
    def test_routes_short_classification_to_small_model(self) -> None:
        service = ModelRoutingService(ModelCatalog.default())

        decision = service.route(RouteRequest(task_type="classify", text="判断这句话的情绪", risk_level="low"))

        self.assertEqual("small-model", decision.model)
        self.assertEqual("low", decision.cost_tier)
        self.assertEqual("large-model", decision.fallback_model)
        self.assertLess(decision.complexity_score, 40)
        self.assertIn("short classification task", decision.reasons)

    def test_routes_high_risk_long_request_to_large_model_with_fallback(self) -> None:
        service = ModelRoutingService(ModelCatalog.default())
        text = "请分析合同中的付款、违约和隐私风险。" * 80

        decision = service.route(RouteRequest(task_type="analysis", text=text, risk_level="high"))

        self.assertEqual("large-model", decision.model)
        self.assertEqual("high", decision.cost_tier)
        self.assertEqual("small-model", decision.fallback_model)
        self.assertGreaterEqual(decision.complexity_score, 70)
        self.assertIn("high risk requires stronger reasoning", decision.reasons)

    def test_rejects_blank_text(self) -> None:
        service = ModelRoutingService(ModelCatalog.default())

        with self.assertRaisesRegex(ValueError, "text must not be blank"):
            service.route(RouteRequest(task_type="classify", text=" "))


if __name__ == "__main__":
    unittest.main()
