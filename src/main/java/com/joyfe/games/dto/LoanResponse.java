package com.joyfe.games.dto;

import com.joyfe.games.model.LoanStatus;

import java.time.LocalDate;

public record LoanResponse(Long id, String isbn, String title, String memberId, String memberName,
                           LocalDate loanDate, LocalDate dueDate, LocalDate returnDate, LoanStatus status) {
}
