package com.joyfe.games.repository;

import com.joyfe.games.model.Loan;

import java.util.List;

public interface LoanRepository extends Repository<Loan, Long> {

    Long nextId();

    List<Loan> findActiveByMember(String memberId);
}
