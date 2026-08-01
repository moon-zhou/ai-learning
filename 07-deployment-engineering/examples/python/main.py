from app.application.health_service import DeploymentHealthService
from app.infrastructure.env_config_loader import MappingConfigLoader
from app.infrastructure.static_dependency_status import StaticDependencyStatusProvider


if __name__ == "__main__":
    service = DeploymentHealthService(
        MappingConfigLoader(
            {
                "MODEL_BASE_URL": "http://localhost:11434",
                "ENVIRONMENT_NAME": "local-demo",
                "REQUEST_TIMEOUT_SECONDS": "10",
            }
        ),
        StaticDependencyStatusProvider({"model-api": True, "vector-store": True}),
    )
    report = service.health_report()
    print({
        "status": report.status,
        "config": report.safe_config,
        "dependencies": {name: status.available for name, status in report.dependencies.items()},
    })
