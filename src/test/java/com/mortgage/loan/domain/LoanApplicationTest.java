//package com.mortgage.loan.domain;
//
//import org.junit.jupiter.api.Test;
//
//import java.math.BigDecimal;
//import java.util.Currency;
//import java.util.UUID;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertNull;
//import static org.junit.jupiter.api.Assertions.assertThrows;
//
//class LoanApplicationTest {
//
//    private static final Currency AUD = Currency.getInstance("AUD");
//    private static final UUID ID = UUID.randomUUID();
//    private static final UUID CUSTOMER_ID = UUID.randomUUID();
//
//    @Test
//    void cannotApproveBeforePriced() {
//        LoanApplication application = createValidDraftApplication();
//
//        LoanApplication submitted = application.submit();
//        assertThrows(IllegalStateException.class, submitted::approve);
//
//        LoanApplication eligibilityPassed = submitted.passEligibility();
//        assertThrows(IllegalStateException.class, eligibilityPassed::approve);
//
//        LoanApplication creditApproved = eligibilityPassed.approveCredit();
//        assertThrows(IllegalStateException.class, creditApproved::approve);
//    }
//
//    @Test
//    void cannotSubmitTwice() {
//        LoanApplication application = createValidDraftApplication();
//        LoanApplication submitted = application.submit();
//
//        IllegalStateException exception = assertThrows(IllegalStateException.class, submitted::submit);
//        assertEquals("Expected status DRAFT but was SUBMITTED", exception.getMessage());
//    }
//
//    @Test
//    void cannotCreateLoanWithLvrOver95Percent() {
//        Money propertyValue = new Money(new BigDecimal("100000"), AUD);
//        Property property = new Property(propertyValue, "123 Main St");
//        Money loanAmount = new Money(new BigDecimal("96000"), AUD); // 96% LVR
//
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () ->
//                LoanApplication.create(ID, CUSTOMER_ID, loanAmount, property)
//        );
//        assertEquals("LVR must not exceed 95%", exception.getMessage());
//    }
//
//    @Test
//    void validFullStateTransition() {
//        LoanApplication application = createValidDraftApplication();
//        assertEquals(LoanStatus.DRAFT, application.getStatus());
//        assertEquals(0, application.getVersion());
//        assertNull(application.getInterestRate());
//
//        LoanApplication submitted = application.submit();
//        assertEquals(LoanStatus.SUBMITTED, submitted.getStatus());
//        assertEquals(1, submitted.getVersion());
//
//        LoanApplication eligibilityPassed = submitted.passEligibility();
//        assertEquals(LoanStatus.ELIGIBILITY_PASSED, eligibilityPassed.getStatus());
//        assertEquals(2, eligibilityPassed.getVersion());
//
//        LoanApplication creditApproved = eligibilityPassed.approveCredit();
//        assertEquals(LoanStatus.CREDIT_APPROVED, creditApproved.getStatus());
//        assertEquals(3, creditApproved.getVersion());
//
//        BigDecimal interestRate = new BigDecimal("5.25");
//        LoanApplication priced = creditApproved.applyPricing(interestRate);
//        assertEquals(LoanStatus.PRICED, priced.getStatus());
//        assertEquals(interestRate, priced.getInterestRate());
//        assertEquals(4, priced.getVersion());
//
//        LoanApplication approved = priced.approve();
//        assertEquals(LoanStatus.APPROVED, approved.getStatus());
//        assertEquals(5, approved.getVersion());
//        assertEquals(ID, approved.getId());
//        assertEquals(CUSTOMER_ID, approved.getCustomerId());
//    }
//
//    private LoanApplication createValidDraftApplication() {
//        Money propertyValue = new Money(new BigDecimal("500000"), AUD);
//        Property property = new Property(propertyValue, "456 Oak Ave");
//        Money loanAmount = new Money(new BigDecimal("400000"), AUD); // 80% LVR
//        return LoanApplication.create(ID, CUSTOMER_ID, loanAmount, property);
//    }
//}
