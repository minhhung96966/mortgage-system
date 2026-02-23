package com.mortgage.loan.application.command;

import java.math.BigDecimal;
import java.util.UUID;

public record CreateLoanCommand(
        UUID loanId,
        UUID customerId,
        BigDecimal loanAmount,
        BigDecimal propertyValue,
        String currency,
        String propertyAddress
) {}
