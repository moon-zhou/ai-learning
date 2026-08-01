from app.domain.observation import Observation, ObservationRecorder


class MemoryObservationRecorder(ObservationRecorder):
    def __init__(self) -> None:
        self.observations: list[Observation] = []

    def record(self, observation: Observation) -> None:
        self.observations.append(observation)
