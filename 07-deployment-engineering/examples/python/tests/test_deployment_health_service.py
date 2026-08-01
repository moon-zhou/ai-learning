import unittest

from app.application.health_service import DeploymentHealthService
from app.domain.config import ConfigError
from app.infrastructure.env_config_loader import MappingConfigLoader
from app.infrastructure.static_dependency_status import StaticDependencyStatusProvider


class DeploymentHealthServiceTest(unittest.TestCase):
    def test_builds_valid_health_report_with_safe_config(self):
        loader = MappingConfigLoader({
            "MODEL_BASE_URL": "https://models.internal",
            "ENVIRONMENT_NAME": "test",
            "REQUEST_TIMEOUT_SECONDS": "15",
            "MODEL_API_KEY": "secret-api-key",
        })
        dependency_provider = StaticDependencyStatusProvider({"model-api": True, "vector-store": False})
        service = DeploymentHealthService(loader, dependency_provider)

        report = service.health_report()

        self.assertEqual("degraded", report.status)
        self.assertEqual("test", report.safe_config["environment_name"])
        self.assertEqual("https://models.internal", report.safe_config["model_base_url"])
        self.assertEqual(15, report.safe_config["request_timeout_seconds"])
        self.assertEqual("[REDACTED]", report.safe_config["model_api_key"])
        self.assertEqual(False, report.dependencies["vector-store"].available)

    def test_rejects_missing_required_model_base_url(self):
        loader = MappingConfigLoader({"ENVIRONMENT_NAME": "test", "REQUEST_TIMEOUT_SECONDS": "10"})
        service = DeploymentHealthService(loader, StaticDependencyStatusProvider({"model-api": True}))

        with self.assertRaisesRegex(ConfigError, "MODEL_BASE_URL is required"):
            service.health_report()


if __name__ == "__main__":
    unittest.main()
