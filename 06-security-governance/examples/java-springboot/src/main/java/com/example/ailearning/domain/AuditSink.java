package com.example.ailearning.domain;

public interface AuditSink {
    void record(AuditEvent event);
}
