from dataclasses import dataclass


@dataclass(frozen=True)
class DependencyStatus:
    name: str
    available: bool


@dataclass(frozen=True)
class HealthReport:
    status: str
    safe_config: dict[str, str | int | None]
    dependencies: dict[str, DependencyStatus]
