package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingNotificationPort
import org.springframework.context.annotation.Profile
import org.springframework.mail.SimpleMailMessage
import org.springframework.mail.javamail.JavaMailSender
import org.springframework.stereotype.Component
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

@Component
@Profile("!dev")
internal class EmailLendingNotificationAdapter(
    private val mailSender: JavaMailSender,
) : LendingNotificationPort {

    override fun sendConfirmation(notification: LendingConfirmationNotification) {
        val text = emailText(
            bookTitle = notification.bookTitle,
            dueAt = notification.dueAt
        )

        val message = SimpleMailMessage().apply {
            setTo(notification.email)
            subject = "Library: Borrow confirmation"
            this.text = text
        }

        mailSender.send(message)
    }

    private fun emailText(bookTitle: String, dueAt: OffsetDateTime): String =
        "You borrowed '$bookTitle'. Please return it until ${dueAt.format(DATE_FORMATTER)}."

    private companion object {
        private val DATE_FORMATTER: DateTimeFormatter =
            DateTimeFormatter.ofPattern("dd.MM.yyyy")
    }
}