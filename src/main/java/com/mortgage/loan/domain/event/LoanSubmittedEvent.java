package com.mortgage.loan.domain.event;

import com.mortgage.shared.domain.AbstractDomainEvent;

import java.util.UUID;

public final class LoanSubmittedEvent extends AbstractDomainEvent {

    public LoanSubmittedEvent(UUID loanId) {
        super(loanId);
    }

    @Override
    public String eventType() {
        return "LoanSubmitted";
    }

    @Override
    public String aggregateType() {
        return "LoanApplication";
    }

}
