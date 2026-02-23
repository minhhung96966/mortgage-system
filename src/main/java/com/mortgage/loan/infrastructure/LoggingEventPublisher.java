package com.mortgage.loan.infrastructure;

import com.mortgage.shared.application.EventPublisher;
import com.mortgage.shared.domain.DomainEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LoggingEventPublisher implements EventPublisher {

    private static final Logger log =
            LoggerFactory.getLogger(LoggingEventPublisher.class);

    @Override
    public void publish(List<DomainEvent> events) {
        for (DomainEvent event : events) {
            log.info(
                    "Publishing event: type={}, aggregateId={}, occurredAt={}",
                    event.eventType(),
                    event.aggregateId(),
                    event.occurredAt()
            );
        }
    }

}
