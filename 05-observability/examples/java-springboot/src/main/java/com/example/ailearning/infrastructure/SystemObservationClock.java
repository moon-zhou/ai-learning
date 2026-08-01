package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.ObservationClock;
import org.springframework.stereotype.Component;

@Component
public class SystemObservationClock implements ObservationClock {
    @Override
    public Long nanoTime() {
        return System.nanoTime();
    }
}
