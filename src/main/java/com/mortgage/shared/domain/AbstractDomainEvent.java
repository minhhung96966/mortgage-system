package com.mortgage.shared.domain;

import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public abstract class AbstractDomainEvent implements DomainEvent {
    private final UUID eventId;
    private final Instant occurredAt;
    private final UUID aggregateId;

    protected AbstractDomainEvent(UUID aggregateId) {
        this.eventId = UUID.randomUUID();
        this.occurredAt = Instant.now();
        this.aggregateId = Objects.requireNonNull(aggregateId);
    }

    @Override
    public UUID eventId() {
        return eventId;
    }

    @Override
    public UUID aggregateId() {
        return aggregateId;
    }

    @Override
    public Instant occurredAt() {
        return occurredAt;
    }

    @Override
    public int eventVersion() {
        return 1;
    }
}

