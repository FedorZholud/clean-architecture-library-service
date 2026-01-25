package com.github.fedorzholud.libraryservice.singlemodule.member.adapter.out

import jakarta.persistence.*
import java.time.OffsetDateTime
import java.util.*

@Entity
@Table(name = "members")
class MemberEntity(
    @Id
    @Column(name = "id", nullable = false)
    val id: UUID,

    @Column(name = "membership_number", nullable = false, unique = true)
    val membershipNumber: String,

    @Column(name = "first_name", nullable = false)
    val firstName: String,

    @Column(name = "last_name", nullable = false)
    val lastName: String,

    @Column(name = "email", nullable = false, unique = true)
    val email: String,

    @Column(name = "phone_number")
    val phoneNumber: String? = null,

    @Column(name = "is_active", nullable = false)
    val isActive: Boolean,

    @Column(name = "inactive_from")
    val inactiveFrom: OffsetDateTime? = null,

    @Column(name = "created_at", nullable = false)
    val createdAt: OffsetDateTime
)