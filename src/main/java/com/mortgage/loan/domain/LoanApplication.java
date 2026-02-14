package com.mortgage.loan.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;
import java.util.UUID;

public final class LoanApplication {

    private static final BigDecimal MAX_LVR = new BigDecimal("0.95");

    private final UUID id;
    private final UUID customerId;
    private final Money loanAmount;
    private final Property property;
    private final LoanStatus status;
    private final BigDecimal interestRate; // null until PRICED
    private final int version;

    private LoanApplication(
            UUID id,
            UUID customerId,
            Money loanAmount,
            Property property,
            LoanStatus status,
            BigDecimal interestRate,
            int version) {

        this.id = Objects.requireNonNull(id);
        this.customerId = Objects.requireNonNull(customerId);
        this.loanAmount = Objects.requireNonNull(loanAmount);
        this.property = Objects.requireNonNull(property);
        this.status = Objects.requireNonNull(status);
        this.interestRate = interestRate;
        this.version = version;
    }

    // ===== Factory Method =====

    public static LoanApplication create(
            UUID id,
            UUID customerId,
            Money loanAmount,
            Property property) {

        validateLvr(loanAmount, property);

        return new LoanApplication(
                id,
                customerId,
                loanAmount,
                property,
                LoanStatus.DRAFT,
                null,
                0
        );
    }

    // ===== Invariants =====

    private static void validateLvr(Money loanAmount, Property property) {
        if (!loanAmount.getCurrency().equals(property.getValue().getCurrency())) {
            throw new IllegalArgumentException("Loan and property currency must match");
        }

        BigDecimal lvr = loanAmount.getAmount()
                .divide(property.getValue().getAmount(), 10, RoundingMode.HALF_UP);

        if (lvr.compareTo(MAX_LVR) > 0) {
            throw new IllegalArgumentException("LVR must not exceed 95%");
        }
    }

    private void ensureStatus(LoanStatus expected) {
        if (this.status != expected) {
            throw new IllegalStateException(
                    "Expected status " + expected + " but was " + this.status
            );
        }
    }

    // ===== State Transitions =====

    public LoanApplication submit() {
        ensureStatus(LoanStatus.DRAFT);
        return nextState(LoanStatus.SUBMITTED, interestRate);
    }

    public LoanApplication passEligibility() {
        ensureStatus(LoanStatus.SUBMITTED);
        return nextState(LoanStatus.ELIGIBILITY_PASSED, interestRate);
    }

    public LoanApplication approveCredit() {
        ensureStatus(LoanStatus.ELIGIBILITY_PASSED);
        return nextState(LoanStatus.CREDIT_APPROVED, interestRate);
    }

    public LoanApplication applyPricing(BigDecimal newInterestRate) {
        ensureStatus(LoanStatus.CREDIT_APPROVED);

        if (newInterestRate == null || newInterestRate.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Interest rate must be positive");
        }

        return nextState(LoanStatus.PRICED, newInterestRate);
    }

    public LoanApplication approve() {
        ensureStatus(LoanStatus.PRICED);
        return nextState(LoanStatus.APPROVED, interestRate);
    }

    public LoanApplication reject() {
        if (status == LoanStatus.APPROVED || status == LoanStatus.DISBURSED) {
            throw new IllegalStateException("Cannot reject after approval or disbursement");
        }
        return nextState(LoanStatus.REJECTED, interestRate);
    }

    private LoanApplication nextState(LoanStatus newStatus, BigDecimal rate) {
        return new LoanApplication(
                id,
                customerId,
                loanAmount,
                property,
                newStatus,
                rate,
                version + 1
        );
    }

    // ===== Getters =====

    public UUID getId() {
        return id;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public Money getLoanAmount() {
        return loanAmount;
    }

    public Property getProperty() {
        return property;
    }

    public LoanStatus getStatus() {
        return status;
    }

    public BigDecimal getInterestRate() {
        return interestRate;
    }

    public int getVersion() {
        return version;
    }

    // ===== Identity Equality =====

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LoanApplication that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
