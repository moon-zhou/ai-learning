import os
from collections.abc import Mapping

from app.domain.config import ConfigError, RuntimeConfig


class MappingConfigLoader:
    def __init__(self, values: Mapping[str, str | None]) -> None:
        self._values = values

    def load(self) -> RuntimeConfig:
        timeout_text = self._values.get("REQUEST_TIMEOUT_SECONDS", "10")
        try:
            timeout_seconds = int(timeout_text or "")
        except ValueError as exc:
            raise ConfigError("REQUEST_TIMEOUT_SECONDS must be an integer") from exc
        return RuntimeConfig(
            model_base_url=self._values.get("MODEL_BASE_URL") or "",
            environment_name=self._values.get("ENVIRONMENT_NAME") or "dev",
            request_timeout_seconds=timeout_seconds,
            model_api_key=self._values.get("MODEL_API_KEY"),
        )


class EnvConfigLoader(MappingConfigLoader):
    def __init__(self) -> None:
        super().__init__(os.environ)
