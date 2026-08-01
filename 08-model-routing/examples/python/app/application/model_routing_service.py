from app.domain.model_route import ModelCatalog, RouteDecision, RouteRequest


class ModelRoutingService:
    def __init__(self, catalog: ModelCatalog) -> None:
        self._catalog = catalog

    def route(self, request: RouteRequest) -> RouteDecision:
        task_type = self._normalize_required(request.task_type, "task_type")
        text = self._normalize_required(request.text, "text")
        risk_level = (request.risk_level or "low").strip().lower()

        score, reasons = self._calculate_complexity(task_type, text, risk_level)
        if score <= self._catalog.small_model.max_complexity:
            selected = self._catalog.small_model
            fallback = self._catalog.large_model
        else:
            selected = self._catalog.large_model
            fallback = self._catalog.small_model

        return RouteDecision(
            model=selected.name,
            fallback_model=fallback.name,
            cost_tier=selected.cost_tier,
            complexity_score=score,
            reasons=reasons,
        )

    def _calculate_complexity(self, task_type: str, text: str, risk_level: str) -> tuple[int, list[str]]:
        score = min(len(text) // 20, 50)
        reasons: list[str] = []

        if task_type == "classify" and len(text) < 500 and risk_level == "low":
            reasons.append("short classification task")
            score += 5
        elif task_type in {"analysis", "reasoning", "compare"}:
            reasons.append("analysis task needs deeper reasoning")
            score += 25
        else:
            reasons.append("general task complexity")
            score += 15

        if len(text) >= 500:
            reasons.append("long input increases context load")
            score += 20
        if risk_level == "high":
            reasons.append("high risk requires stronger reasoning")
            score += 30
        elif risk_level == "medium":
            reasons.append("medium risk increases review need")
            score += 15

        return min(score, 100), reasons

    @staticmethod
    def _normalize_required(value: str, field_name: str) -> str:
        if value is None or not value.strip():
            raise ValueError(f"{field_name} must not be blank")
        return value.strip().lower() if field_name == "task_type" else value.strip()
