package com.mortgage.loan.application;

import com.mortgage.loan.application.command.CreateLoanCommand;
import com.mortgage.loan.domain.LoanApplication;
import com.mortgage.loan.domain.LoanRepository;
import com.mortgage.loan.domain.Money;
import com.mortgage.loan.domain.Property;
import com.mortgage.shared.application.EventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class LoanApplicationService {
    private final LoanRepository loanRepository;
    private final EventPublisher eventPublisher;

    public LoanApplicationService(
            LoanRepository loanRepository,
            EventPublisher eventPublisher) {
        this.loanRepository = loanRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public UUID createLoan(CreateLoanCommand command) {

        Money loanMoney = new Money(
                command.loanAmount(),
                java.util.Currency.getInstance(command.currency())
        );

        Property property = new Property(
                new Money(
                        command.propertyValue(),
                        java.util.Currency.getInstance(command.currency())
                ),
                command.propertyAddress()
        );

        LoanApplication loan = LoanApplication.create(
                command.loanId(),
                command.customerId(),
                loanMoney,
                property
        );

        loan = loan.submit(); // auto submit on creation

        loanRepository.save(loan);

        eventPublisher.publish(loan.getDomainEvents());

        loan = loan.clearEvents();

        return loan.getId();
    }
}
