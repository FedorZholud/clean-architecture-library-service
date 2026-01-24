package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingConfirmationNotification
import com.twilio.Twilio
import com.twilio.rest.api.v2010.account.Message
import com.twilio.type.PhoneNumber
import jakarta.annotation.PostConstruct
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

@Component
@Profile("!dev")
class SmsLendingNotificationChannel(
    @Value("\${twilio.account-sid}") private val accountSid: String,
    @Value("\${twilio.auth-token}") private val authToken: String,
    @Value("\${twilio.from-number}") private val fromNumber: String,
) : LendingNotificationChannel {

    @PostConstruct
    fun init() {
        Twilio.init(accountSid, authToken)
    }

    override fun sendConfirmation(notification: LendingConfirmationNotification) {
        val phoneNumber = notification.phoneNumber ?: return

        val text = smsText(notification.bookTitle, notification.dueAt)

        Message.creator(
            PhoneNumber(phoneNumber),
            PhoneNumber(fromNumber),
            text
        ).create()
    }

    private fun smsText(bookTitle: String, dueAt: OffsetDateTime): String =
        "Borrowed '$bookTitle'. Due: ${dueAt.format(DATE_FORMATTER)}."

    private companion object {
        private val DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    }
}