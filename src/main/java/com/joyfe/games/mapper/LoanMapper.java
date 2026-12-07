package com.joyfe.games.mapper;

import com.joyfe.games.dto.LoanResponse;
import com.joyfe.games.model.Book;
import com.joyfe.games.model.Loan;
import com.joyfe.games.model.Member;
import org.springframework.stereotype.Component;

@Component
public class LoanMapper {

    public LoanResponse toResponse(Loan loan, Book book, Member member) {
        return new LoanResponse(loan.id(), loan.isbn(), book.getTitle(), member.id(), member.name(),
                loan.loanDate(), loan.dueDate(), loan.returnDate(), loan.status());
    }
}
