package com.github.fedorzholud.libraryservice.singlemodule.lending.application

import com.github.fedorzholud.libraryservice.singlemodule.book.application.port.out.BookRepository
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.Book
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.`in`.LendBookCommand
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.`in`.LendBookUseCase
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingNotificationPort
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LoanRepository
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.Loan
import com.github.fedorzholud.libraryservice.singlemodule.member.application.port.out.MemberRepository
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.Member
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId
import io.mockk.*
import org.junit.jupiter.api.Test

class LendingServiceTest {

    @Test
    fun `lending use case should send confirmation `() {
        // Arrange
        val member: Member = mockk<Member>()
        every { member.id } returns MemberId()
        every { member.email } returns "dummy@example.com"

        val book: Book = mockk<Book>()
        every { book.id } returns BookId()
        every { book.title } returns "Dummy title"

        val lendBookCommand = LendBookCommand(book.id, member.id, 14)

        val loanRepository: LoanRepository = mockk<LoanRepository>()
        every { loanRepository.activeLoansCountForMember(lendBookCommand.memberId) } returns 0
        every { loanRepository.isBookLend(lendBookCommand.bookId) } returns false
        every { loanRepository.save(any()) } returns mockk<Loan>()

        val memberRepository: MemberRepository = mockk<MemberRepository>()
        every { memberRepository.memberById(lendBookCommand.memberId) } returns member

        val bookRepository: BookRepository = mockk<BookRepository>()
        every { bookRepository.bookById(lendBookCommand.bookId) } returns book

        val lendingNotificationPort: LendingNotificationPort = mockk<LendingNotificationPort>()

        val lendingUseCase: LendBookUseCase = LendingService(loanRepository, memberRepository, bookRepository, lendingNotificationPort)

        // Act
        val result = lendingUseCase.lend(lendBookCommand)

        // Assert
        verify(exactly = 1) { lendingNotificationPort.sendConfirmation(any())}
    }
}