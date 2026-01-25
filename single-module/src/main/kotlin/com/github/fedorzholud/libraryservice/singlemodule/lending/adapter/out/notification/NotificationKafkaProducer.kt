package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingNotificationPort
import org.springframework.context.annotation.Profile
import org.springframework.kafka.core.KafkaTemplate
import org.springframework.stereotype.Component
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

@Component
@Profile("!dev")
internal class NotificationKafkaProducer(
    private val kafkaTemplate: KafkaTemplate<String, SendNotificationMessage>
) : LendingNotificationPort {

    override fun sendConfirmation(notification: LendingConfirmationNotification) {
        val message = SendNotificationMessage(
            email = notification.email,
            phoneNumber = notification.phoneNumber,
            message = buildMessage(notification.bookTitle, notification.dueAt)
        )

        kafkaTemplate.send(NOTIFICATION_TOPIC, message)
            .whenComplete { _, ex ->
                if (ex != null) {
                    println("Kafka notification failed: ${ex.message}")
                } else {
                    println("Kafka notification sent")
                }
            }
    }

    private fun buildMessage(bookTitle: String, dueAt: OffsetDateTime): String =
        "You borrowed '$bookTitle'. Please return it until ${dueAt.format(DATE_FORMATTER)}."

    private companion object {
        private const val NOTIFICATION_TOPIC = "lending.notifications.send"
        private val DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy")
    }
}