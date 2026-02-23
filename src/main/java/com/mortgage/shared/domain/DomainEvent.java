package com.mortgage.shared.domain;

import java.time.Instant;
import java.util.UUID;

public interface DomainEvent {

    UUID eventId();

    String eventType();

    String aggregateType();

    UUID aggregateId();

    Instant occurredAt();

    int eventVersion();

}
