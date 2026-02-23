package com.mortgage.loan.domain.event;

import com.mortgage.shared.domain.AbstractDomainEvent;

import java.util.UUID;

public final class LoanRejectedEvent extends AbstractDomainEvent {

    public LoanRejectedEvent(UUID loanId) {
        super(loanId);
    }

    @Override
    public String eventType() {
        return "LoanRejected";
    }

    @Override
    public String aggregateType() {
        return "LoanApplication";
    }

}
