package com.github.fedorzholud.libraryservice.singlemodule.book.adapter.`in`

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.*

data class BookDto(
    @JsonProperty("id", required = true) val id: UUID,
    @JsonProperty("title", required = true) val title: String,
    @JsonProperty("isAvailable", required = true) val isAvailable: Boolean,
    @JsonProperty("createdAt", required = true) val createdAt: OffsetDateTime,
)
