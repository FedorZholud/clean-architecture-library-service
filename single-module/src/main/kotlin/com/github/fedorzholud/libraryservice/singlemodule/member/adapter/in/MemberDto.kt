package com.github.fedorzholud.libraryservice.singlemodule.member.adapter.`in`

import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.*

data class MemberDto(
    @JsonProperty("id", required = true) val id: UUID,
    @JsonProperty("membershipNumber", required = true) val membershipNumber: String,
    @JsonProperty("firstName", required = true) val firstName: String,
    @JsonProperty("lastName", required = true) val lastName: String,
    @JsonProperty("email", required = true) val email: String,
    @JsonProperty("phoneNumber") val phoneNumber: String? = null,
    @JsonProperty("isActive", required = true) val isActive: Boolean,
    @JsonProperty("inactiveFrom") val inactiveFrom: OffsetDateTime? = null,
    @JsonProperty("createdAt", required = true) val createdAt: OffsetDateTime,
)
