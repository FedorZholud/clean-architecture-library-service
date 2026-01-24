package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.`in`

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotNull
import jakarta.validation.constraints.Positive
import java.util.*

data class LendBookRequestDto(
    @field:NotNull
    @JsonProperty("bookId", required = true)
    val bookId: UUID,

    @field:NotNull
    @JsonProperty("memberId", required = true)
    val memberId: UUID,

    @field:Positive
    @JsonProperty("loanPeriodDays")
    val loanPeriodDays: Int? = null,
)
