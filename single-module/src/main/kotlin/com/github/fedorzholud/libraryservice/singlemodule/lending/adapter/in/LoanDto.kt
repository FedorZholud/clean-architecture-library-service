package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.`in`

import com.fasterxml.jackson.annotation.JsonProperty
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.LoanStatus
import java.time.OffsetDateTime
import java.util.*

data class LoanDto(
    @JsonProperty("id", required = true) val id: UUID,
    @JsonProperty("bookId", required = true) val bookId: UUID,
    @JsonProperty("memberId", required = true) val memberId: UUID,
    @JsonProperty("status", required = true) val status: LoanStatus,
    @JsonProperty("dueAt", required = true) val dueAt: OffsetDateTime,
    @JsonProperty("returnedAt") val returnedAt: OffsetDateTime? = null,
    @JsonProperty("createdAt", required = true) val createdAt: OffsetDateTime,
)