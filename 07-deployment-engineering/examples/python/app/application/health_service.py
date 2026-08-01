from typing import Protocol

from app.domain.config import RuntimeConfig
from app.domain.health import DependencyStatus, HealthReport


class ConfigLoader(Protocol):
    def load(self) -> RuntimeConfig:
        raise NotImplementedError


class DependencyStatusProvider(Protocol):
    def check(self) -> dict[str, DependencyStatus]:
        raise NotImplementedError


class DeploymentHealthService:
    def __init__(self, config_loader: ConfigLoader, dependency_status_provider: DependencyStatusProvider) -> None:
        self._config_loader = config_loader
        self._dependency_status_provider = dependency_status_provider

    def health_report(self) -> HealthReport:
        config = self._config_loader.load()
        dependencies = self._dependency_status_provider.check()
        overall_status = "up" if all(status.available for status in dependencies.values()) else "degraded"
        return HealthReport(
            status=overall_status,
            safe_config=config.safe_output(),
            dependencies=dependencies,
        )
