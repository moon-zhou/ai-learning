package com.example.ailearning.infrastructure;

import com.example.ailearning.domain.AuditEvent;
import com.example.ailearning.domain.AuditSink;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Component;

@Component
public class InMemoryAuditSink implements AuditSink {
    private final List<AuditEvent> events = new ArrayList<>();

    @Override
    public void record(AuditEvent event) {
        events.add(event);
    }

    public List<AuditEvent> events() {
        return Collections.unmodifiableList(events);
    }
}
