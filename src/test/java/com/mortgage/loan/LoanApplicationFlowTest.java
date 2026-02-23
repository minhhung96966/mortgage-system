package com.mortgage.loan;

import com.mortgage.loan.application.LoanApplicationService;
import com.mortgage.loan.application.command.CreateLoanCommand;
import com.mortgage.loan.domain.LoanApplication;
import com.mortgage.loan.domain.LoanRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.UUID;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@SpringBootTest(
        properties = {
                "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration"
        })
class LoanApplicationFlowTest {
    @Autowired
    LoanApplicationService service;

    @Autowired
    LoanRepository repository;

    @Test
    void should_create_and_submit_loan() {

        UUID loanId = UUID.randomUUID();

        CreateLoanCommand command = new CreateLoanCommand(
                loanId,
                UUID.randomUUID(),
                new BigDecimal("500000"),
                new BigDecimal("800000"),
                Currency.getInstance("AUD").getCurrencyCode(),
                "Sydney"
        );

        service.createLoan(command);

        LoanApplication saved =
                repository.findById(loanId).orElseThrow();

        assertThat(saved.getStatus().name()).isEqualTo("SUBMITTED");
    }
}
