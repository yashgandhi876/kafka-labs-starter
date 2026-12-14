package com.example.practice.lab7;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.Instant;

// Lab 7 · Idempotent consumer. The primary key is the event id,
// so a second insert of the same event fails.
@Entity
public class ProcessedEvent {
    @Id String eventId;

    // TODO 1: add an Instant processedAt field, set to Instant.now().

    protected ProcessedEvent() {}
    public ProcessedEvent(String eventId) { this.eventId = eventId; }
}
