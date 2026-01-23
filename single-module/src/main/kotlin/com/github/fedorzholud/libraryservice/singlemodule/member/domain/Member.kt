package com.github.fedorzholud.libraryservice.singlemodule.member.domain

import java.time.OffsetDateTime
import java.util.*

data class Member(
    val id: MemberId = MemberId(),
    val membershipNumber: String,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String? = null,
    val isActive: Boolean,
    val inactiveFrom: OffsetDateTime? = null,
    val createdAt: OffsetDateTime = OffsetDateTime.now()
)

data class MemberId(
    val value: UUID = UUID.randomUUID()
)
