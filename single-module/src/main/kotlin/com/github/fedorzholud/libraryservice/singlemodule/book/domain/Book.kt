package com.github.fedorzholud.libraryservice.singlemodule.book.domain

import java.time.OffsetDateTime
import java.util.*

data class Book(
    val id: BookId,
    val title: String,
    val isAvailable: Boolean,
    val createdAt: OffsetDateTime = OffsetDateTime.now(),
)

data class BookId(
    val value: UUID = UUID.randomUUID()
)
