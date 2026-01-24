package com.github.fedorzholud.libraryservice.singlemodule.lending.application

import com.github.fedorzholud.libraryservice.singlemodule.book.application.port.out.BookRepository
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookNotFoundException
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.`in`.LendBookCommand
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.`in`.LendBookUseCase
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingNotificationPort
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LoanRepository
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.*
import com.github.fedorzholud.libraryservice.singlemodule.member.application.port.out.MemberRepository
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.time.OffsetDateTime

@Service
@Transactional
internal class LendingService(
    private val loanRepository: LoanRepository,
    private val memberRepository: MemberRepository,
    private val bookRepository: BookRepository,
    private val lendingNotificationPort: LendingNotificationPort
) : LendBookUseCase {

    override fun lend(command: LendBookCommand): Loan {
        val member = memberRepository.memberById(command.memberId)
            ?: throw MemberNotFoundException(memberId = command.memberId)

        val activeLoans = loanRepository.activeLoansCountForMember(command.memberId)
        if (activeLoans >= MAX_ACTIVE_LOANS) {
            throw LendingLimitExceededException(
                memberId = command.memberId,
                message = "Loan limit exceeded for member ${command.memberId.value}"
            )
        }

        val book = bookRepository.bookById(command.bookId)
            ?: throw BookNotFoundException(bookId = command.bookId)

        val isBookLend = loanRepository.isBookLend(command.bookId)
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

        val savedLoan = loanRepository.save(loan)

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