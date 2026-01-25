package com.github.fedorzholud.libraryservice.multimodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingNotificationPort
import io.quarkus.arc.profile.UnlessBuildProfile
import jakarta.enterprise.context.ApplicationScoped
import org.eclipse.microprofile.reactive.messaging.Channel
import org.eclipse.microprofile.reactive.messaging.Emitter
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

@ApplicationScoped
@UnlessBuildProfile("dev")
internal class NotificationKafkaProducer(
    @Channel(OUTPUT_CHANNEL) private val emitter: Emitter<SendNotificationMessage>
) : LendingNotificationPort {

    override fun sendConfirmation(notification: LendingConfirmationNotification) {
        val message = SendNotificationMessage(
            email = notification.email,
            phoneNumber = notification.phoneNumber,
            message = buildMessage(notification.bookTitle, notification.dueAt)
        )

        emitter.send(message)
    }

    private fun buildMessage(bookTitle: String, dueAt: OffsetDateTime): String =
        "You borrowed '$bookTitle'. Please return it until ${dueAt.format(DATE_FORMATTER)}."

    private companion object {
        private const val OUTPUT_CHANNEL = "lending-notifications-out"
        private val DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    }
}