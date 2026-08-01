package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.Observation;
import com.example.ailearning.domain.ObservationRecorder;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class MemoryObservationRecorder implements ObservationRecorder {
    private final List<Observation> observations = new ArrayList<>();

    @Override
    public void record(Observation observation) {
        observations.add(observation);
    }

    public List<Observation> observations() {
        return List.copyOf(observations);
    }
}
