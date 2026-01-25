package com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out

import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.multimodule.lending.domain.Loan
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId

interface Loans {

    fun save(loan: Loan): Loan

    fun activeLoansCountForMember(memberId: MemberId): Int

    fun isActiveLoanForBook(bookId: BookId): Boolean
}