package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter

import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.`in`.LendBookRequestDto
import com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.`in`.LoanDto
import com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.persistence.LoanEntity
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.`in`.LendBookCommand
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.Loan
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.LoanId
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.LoanStatus
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId
import java.time.OffsetDateTime

fun LendBookRequestDto.toCommand(): LendBookCommand =
    LendBookCommand(
        bookId = BookId(bookId),
        memberId = MemberId(memberId),
        loanPeriodDays = loanPeriodDays
    )

fun Loan.toDto(): LoanDto =
    LoanDto(
        id = id.value,
        bookId = bookId.value,
        memberId = memberId.value,
        status = status,
        dueAt = dueAt,
        returnedAt = returnedAt,
        createdAt = createdAt,
    )

fun LoanEntity.toDomain(): Loan {
    val now = OffsetDateTime.now()
    return Loan(
        id = LoanId(id),
        bookId = BookId(bookId),
        memberId = MemberId(memberId),
        status = when {
            returnedAt != null -> LoanStatus.RETURNED
            dueAt.isBefore(now) -> LoanStatus.PAST_DUE
            else -> LoanStatus.ACTIVE
        },
        dueAt = dueAt,
        returnedAt = returnedAt,
        createdAt = createdAt
    )
}

fun Loan.toEntity(): LoanEntity =
    LoanEntity(
        id = id.value,
        bookId = bookId.value,
        memberId = memberId.value,
        dueAt = dueAt,
        returnedAt = returnedAt,
        createdAt = createdAt
    )