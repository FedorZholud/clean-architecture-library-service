package com.github.fedorzholud.libraryservice.singlemodule.lending.domain

import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId
import java.time.OffsetDateTime
import java.util.*

data class Loan(
    val id: LoanId = LoanId(),
    val bookId: BookId,
    val memberId: MemberId,
    val status: LoanStatus,
    val dueAt: OffsetDateTime,
    val returnedAt: OffsetDateTime? = null,
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
)

data class LoanId(
    val value: UUID = UUID.randomUUID()
)

enum class LoanStatus {
    ACTIVE,
    RETURNED,
    PAST_DUE
}
