package com.mortgage.loan.infrastructure;

import com.mortgage.loan.domain.LoanApplication;
import com.mortgage.loan.domain.LoanRepository;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Repository
public class InMemoryLoanRepository implements LoanRepository {

    private final Map<UUID, LoanApplication> storage = new HashMap<>();

    @Override
    public Optional<LoanApplication> findById(UUID id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public LoanApplication save(LoanApplication loan) {
        storage.put(loan.getId(), loan);
        return loan;
    }

}
