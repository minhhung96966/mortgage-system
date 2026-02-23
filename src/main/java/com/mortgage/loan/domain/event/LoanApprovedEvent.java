package com.mortgage.loan.domain.event;

import com.mortgage.shared.domain.AbstractDomainEvent;

import java.util.UUID;

public final class LoanApprovedEvent extends AbstractDomainEvent {

    public LoanApprovedEvent(UUID loanId) {
        super(loanId);
    }

    @Override
    public String eventType() {
        return "LoanApproved";
    }

    @Override
    public String aggregateType() {
        return "LoanApplication";
    }

}
