import json
from dataclasses import asdict

from app.application.observed_step_runner import ObservedStepRunner
from app.infrastructure.memory_observation_recorder import MemoryObservationRecorder


if __name__ == "__main__":
    recorder = MemoryObservationRecorder()
    runner = ObservedStepRunner(recorder)
    answer = runner.run(
        trace_id="trace-demo-1",
        step_name="generate",
        metadata={"model": "deterministic", "prompt": "do not log this"},
        operation=lambda: "ok",
    )
    print(json.dumps({"answer": answer, "observations": [asdict(item) for item in recorder.observations]}, ensure_ascii=False, indent=2))
