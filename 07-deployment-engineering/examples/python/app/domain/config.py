from dataclasses import dataclass
from urllib.parse import urlparse


class ConfigError(ValueError):
    pass


@dataclass(frozen=True)
class RuntimeConfig:
    model_base_url: str
    environment_name: str
    request_timeout_seconds: int
    model_api_key: str | None = None

    def __post_init__(self) -> None:
        if not self.model_base_url or not self.model_base_url.strip():
            raise ConfigError("MODEL_BASE_URL is required")
        parsed = urlparse(self.model_base_url)
        if parsed.scheme not in {"http", "https"} or not parsed.netloc:
            raise ConfigError("MODEL_BASE_URL must be an http(s) URL")
        if not self.environment_name or not self.environment_name.strip():
            raise ConfigError("ENVIRONMENT_NAME is required")
        if self.request_timeout_seconds < 1 or self.request_timeout_seconds > 60:
            raise ConfigError("REQUEST_TIMEOUT_SECONDS must be between 1 and 60")

    def safe_output(self) -> dict[str, str | int | None]:
        return {
            "model_base_url": self.model_base_url,
            "environment_name": self.environment_name,
            "request_timeout_seconds": self.request_timeout_seconds,
            "model_api_key": "[REDACTED]" if self.model_api_key else None,
        }
