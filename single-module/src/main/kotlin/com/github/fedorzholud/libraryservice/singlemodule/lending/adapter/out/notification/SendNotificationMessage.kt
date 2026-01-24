package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.notification

import com.fasterxml.jackson.annotation.JsonProperty

data class SendNotificationMessage(
    @JsonProperty("email", required = true) val email: String,
    @JsonProperty("phoneNumber") val phoneNumber: String? = null,
    @JsonProperty("message", required = true) val message: String,
)