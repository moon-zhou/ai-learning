from app.domain.health import DependencyStatus


class StaticDependencyStatusProvider:
    def __init__(self, availability: dict[str, bool]) -> None:
        self._availability = availability

    def check(self) -> dict[str, DependencyStatus]:
        if not self._availability:
            raise ValueError("at least one dependency must be configured")
        return {name: DependencyStatus(name=name, available=available) for name, available in self._availability.items()}
