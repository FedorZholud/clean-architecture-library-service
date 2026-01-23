package com.github.fedorzholud.libraryservice.singlemodule.member.adapter.`in`

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.Email
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateMemberDto(
    @field:NotBlank
    @field:Size(max = 100)
    @JsonProperty("firstName", required = true)
    val firstName: String,

    @field:NotBlank
    @field:Size(max = 100)
    @JsonProperty("lastName", required = true)
    val lastName: String,

    @field:NotBlank
    @field:Email
    @field:Size(max = 255)
    @JsonProperty("email", required = true)
    val email: String,

    @field:Size(max = 30)
    @JsonProperty("phoneNumber")
    val phoneNumber: String? = null,
)
