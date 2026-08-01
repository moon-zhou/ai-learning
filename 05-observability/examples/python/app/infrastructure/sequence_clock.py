from app.domain.observation import ObservationClock


class SequenceClock(ObservationClock):
    def __init__(self, timestamps: list[float]) -> None:
        if not timestamps:
            raise ValueError("timestamps must not be empty")
        self._timestamps = timestamps
        self._index = 0

    def now(self) -> float:
        if self._index >= len(self._timestamps):
            return self._timestamps[-1]
        value = self._timestamps[self._index]
        self._index += 1
        return value
