from dataclasses import dataclass


@dataclass(frozen=True)
class RouteRequest:
    task_type: str
    text: str
    risk_level: str = "low"


@dataclass(frozen=True)
class ModelProfile:
    name: str
    cost_tier: str
    max_complexity: int


@dataclass(frozen=True)
class RouteDecision:
    model: str
    fallback_model: str
    cost_tier: str
    complexity_score: int
    reasons: list[str]


@dataclass(frozen=True)
class ModelCatalog:
    small_model: ModelProfile
    large_model: ModelProfile

    @classmethod
    def default(cls) -> "ModelCatalog":
        return cls(
            small_model=ModelProfile("small-model", "low", 39),
            large_model=ModelProfile("large-model", "high", 100),
        )
