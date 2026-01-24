package com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.`in`

import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.Loan
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId

/**
 * Use case representing the business operation of lending a book to a library member.
 *
 * This use case encapsulates the core business rules related to book lending,
 * such as checking book availability, validating the member, enforcing lending limits,
 * and creating a new loan.
 *
 * It belongs to the application layer and acts as an inbound port, defining
 * how external layers (e.g. REST controllers, messaging adapters, CLI)
 * can initiate the lending process.
 *
 * The implementation coordinates multiple domain aggregates (Book, Member, Loan)
 * through repository ports, while keeping the domain model free from
 * infrastructure and orchestration concerns.
 *
 * Following Clean Architecture principles, callers depend on this abstraction
 * rather than on any concrete implementation.
 */
interface LendBookUseCase {

    /**
     * Lends a book to a member using the provided command.
     *
     * This operation creates a new active loan for the given book and member
     * and updates the system state accordingly.
     *
     * @param command [LendBookCommand] - the data required to perform the lending operation
     * @return the created [Loan] representing the lending
     *
     * @throws BookNotFoundException if the book does not exist
     * @throws MemberNotFoundException if the member does not exist
     * @throws BookNotAvailableException if the book is already lent
     * @throws LendingLimitExceededException if the member has reached the maximum number of active loans
     */
    fun lend(command: LendBookCommand): Loan
}

/**
 * Command object carrying the data required to lend a book to a library member.
 *
 * This command represents the input to the {@link LendBookUseCase} and belongs
 * to the application layer. It contains only the information provided by the
 * external caller and does not include any business logic or validation rules.
 *
 * Optional values may be omitted by the caller. In such cases, the corresponding
 * business defaults (e.g. the standard loan period) are applied by the use case
 * implementation.
 *
 * @property bookId [BookId] - the identifier of the book to be lent
 * @property memberId [MemberId] - the identifier of the member borrowing the book
 * @property loanPeriodDays the requested loan period in days; if {@code null},
 * the use case applies the default loan period
 */
data class LendBookCommand(
    val bookId: BookId,
    val memberId: MemberId,
    val loanPeriodDays: Int?
)