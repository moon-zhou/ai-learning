from time import perf_counter

from app.domain.observation import (
    Observation,
    ObservationClock,
    ObservationRecorder,
    ObservedOperation,
    StepStatus,
    T,
)

_SENSITIVE_KEYS = ("prompt", "payload", "token", "secret", "password", "key", "input", "output")


class PerfCounterClock:
    def now(self) -> float:
        return perf_counter()


class ObservedStepRunner:
    def __init__(self, recorder: ObservationRecorder, clock: ObservationClock | None = None) -> None:
        self._recorder = recorder
        self._clock = clock or PerfCounterClock()

    def run(
        self,
        trace_id: str,
        step_name: str,
        metadata: dict[str, str],
        operation: ObservedOperation[T],
    ) -> T:
        start = self._clock.now()
        safe_metadata = self._sanitize_metadata(metadata)
        try:
            result = operation()
        except Exception as exc:
            self._recorder.record(
                Observation(
                    trace_id=trace_id,
                    step_name=step_name,
                    status=StepStatus.FAILED,
                    latency_ms=self._elapsed_ms(start),
                    metadata=safe_metadata,
                    error_message=str(exc),
                )
            )
            raise

        self._recorder.record(
            Observation(
                trace_id=trace_id,
                step_name=step_name,
                status=StepStatus.SUCCESS,
                latency_ms=self._elapsed_ms(start),
                metadata=safe_metadata,
            )
        )
        return result

    def _elapsed_ms(self, start: float) -> int:
        return int(round((self._clock.now() - start) * 1000))

    def _sanitize_metadata(self, metadata: dict[str, str]) -> dict[str, str]:
        return {
            key: value
            for key, value in metadata.items()
            if key and not any(marker in key.lower() for marker in _SENSITIVE_KEYS)
        }
