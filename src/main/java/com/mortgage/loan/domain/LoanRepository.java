package com.mortgage.loan.domain;

import java.util.Optional;
import java.util.UUID;

public interface LoanRepository {

    Optional<LoanApplication> findById(UUID id);

    LoanApplication save(LoanApplication loan);

}
