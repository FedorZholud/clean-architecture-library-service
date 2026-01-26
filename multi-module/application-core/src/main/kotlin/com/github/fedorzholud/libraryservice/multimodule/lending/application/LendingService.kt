package com.github.fedorzholud.libraryservice.multimodule.lending.application

import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookNotFoundException
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.`in`.LendBookCommand
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.`in`.LendBookUseCase
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingNotificationPort
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.Loans
import com.github.fedorzholud.libraryservice.multimodule.lending.domain.*
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberNotFoundException
import java.time.OffsetDateTime

internal class LendingService(
    private val loans: Loans,
    private val members: Members,
    private val books: Books,
    private val lendingNotificationPort: LendingNotificationPort
) : LendBookUseCase {

    override fun lend(command: LendBookCommand): Loan {
        val member = members.memberById(command.memberId)
            ?: throw MemberNotFoundException(memberId = command.memberId)

        val activeLoans = loans.activeLoansCountForMember(command.memberId)
        if (activeLoans >= MAX_ACTIVE_LOANS) {
            throw LendingLimitExceededException(
                memberId = command.memberId,
                message = "Loan limit exceeded for member ${command.memberId.value}"
            )
        }

        val book = books.bookById(command.bookId)
            ?: throw BookNotFoundException(bookId = command.bookId)

        val isBookLend = loans.isActiveLoanForBook(command.bookId)
        if (isBookLend) {
            throw BookNotAvailableException(
                bookId = command.bookId,
                message = "Book ${command.bookId.value} is not available"
            )
        }

        val loanPeriodDays = command.loanPeriodDays ?: DEFAULT_LOAN_PERIOD_DAYS
        val dueAt = OffsetDateTime.now().plusDays(loanPeriodDays.toLong())

        val loan = Loan(
            id = LoanId(),
            memberId = command.memberId,
            bookId = command.bookId,
            status = LoanStatus.ACTIVE,
            dueAt = dueAt,
        )

        val savedLoan = loans.save(loan)

        lendingNotificationPort.sendConfirmation(
            LendingConfirmationNotification(
                email = member.email,
                bookTitle = book.title,
                dueAt = savedLoan.dueAt,
                phoneNumber = member.phoneNumber,
            )
        )

        return savedLoan
    }

    private companion object {
        private const val DEFAULT_LOAN_PERIOD_DAYS = 14
        private const val MAX_ACTIVE_LOANS = 3
    }
}