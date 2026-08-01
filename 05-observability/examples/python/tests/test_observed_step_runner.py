import unittest

from app.application.observed_step_runner import ObservedStepRunner
from app.domain.observation import StepStatus
from app.infrastructure.memory_observation_recorder import MemoryObservationRecorder
from app.infrastructure.sequence_clock import SequenceClock


class ObservedStepRunnerTest(unittest.TestCase):
    def test_records_success_without_sensitive_payload(self) -> None:
        recorder = MemoryObservationRecorder()
        runner = ObservedStepRunner(recorder, SequenceClock([1.0, 1.125]))

        result = runner.run(
            trace_id="trace-1",
            step_name="generate",
            metadata={"model": "deterministic", "prompt": "secret prompt"},
            operation=lambda: "answer",
        )

        self.assertEqual("answer", result)
        observation = recorder.observations[0]
        self.assertEqual("trace-1", observation.trace_id)
        self.assertEqual(StepStatus.SUCCESS, observation.status)
        self.assertEqual(125, observation.latency_ms)
        self.assertEqual({"model": "deterministic"}, observation.metadata)
        self.assertIsNone(observation.error_message)

    def test_records_failure_and_reraises(self) -> None:
        recorder = MemoryObservationRecorder()
        runner = ObservedStepRunner(recorder, SequenceClock([2.0, 2.05]))

        def fail() -> str:
            raise ValueError("model rejected request")

        with self.assertRaisesRegex(ValueError, "model rejected request"):
            runner.run("trace-2", "generate", {"token": "secret"}, fail)

        observation = recorder.observations[0]
        self.assertEqual(StepStatus.FAILED, observation.status)
        self.assertEqual(50, observation.latency_ms)
        self.assertEqual({}, observation.metadata)
        self.assertEqual("model rejected request", observation.error_message)


if __name__ == "__main__":
    unittest.main()
