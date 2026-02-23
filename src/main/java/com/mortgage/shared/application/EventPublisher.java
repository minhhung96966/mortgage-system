package com.mortgage.shared.application;

import com.mortgage.shared.domain.DomainEvent;

import java.util.List;

public interface EventPublisher {
    void publish(List<DomainEvent> events);
}
