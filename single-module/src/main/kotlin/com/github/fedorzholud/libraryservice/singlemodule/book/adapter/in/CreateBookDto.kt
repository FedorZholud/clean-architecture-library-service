package com.github.fedorzholud.libraryservice.singlemodule.book.adapter.`in`

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateBookDto(
    @field:NotBlank
    @field:Size(max = 200)
    @JsonProperty("title", required = true)
    val title: String,
)
