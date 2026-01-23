package com.github.fedorzholud.libraryservice.singlemodule.book.adapter.out

import jakarta.persistence.*
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "books")
class BookEntity(
    @Id
    @Column(name = "id", nullable = false)
    val id: UUID,

    @Column(name = "title", nullable = false)
    val title: String,

    @Column(name = "is_available", nullable = false)
    val isAvailable: Boolean,

    @Column(name = "created_at", nullable = false)
    val createdAt: OffsetDateTime
)