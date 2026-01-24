package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.persistence

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "loans")
class LoanEntity(

    @Id
    @Column(name = "id", nullable = false)
    val id: UUID,

    @Column(name = "book_id", nullable = false)
    val bookId: UUID,

    @Column(name = "member_id", nullable = false)
    val memberId: UUID,

    @Column(name = "due_at", nullable = false)
    val dueAt: OffsetDateTime,

    @Column(name = "returned_at")
    val returnedAt: OffsetDateTime? = null,

    @Column(name = "created_at", nullable = false)
    val createdAt: OffsetDateTime
)