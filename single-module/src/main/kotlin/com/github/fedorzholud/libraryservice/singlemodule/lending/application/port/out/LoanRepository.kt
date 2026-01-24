package com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out

import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.Loan
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId

interface LoanRepository {

    fun save(loan: Loan): Loan

    fun activeLoansCountForMember(memberId: MemberId): Int

    fun isBookLend(bookId: BookId): Boolean
}