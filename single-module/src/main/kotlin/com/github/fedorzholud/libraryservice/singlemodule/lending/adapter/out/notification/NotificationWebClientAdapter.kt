package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingNotificationPort
import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Profile
import org.springframework.http.MediaType
import org.springframework.stereotype.Component
import org.springframework.web.reactive.function.client.WebClient
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter

@Component
@Profile("!dev")
class NotificationWebClientAdapter(
    webClientBuilder: WebClient.Builder,
    @Value("\${notification.service.base-url}") baseUrl: String,
) : LendingNotificationPort {

    private val client: WebClient = webClientBuilder.baseUrl(baseUrl).build()

    override fun sendConfirmation(notification: LendingConfirmationNotification) {
        val dto = SendNotificationDto(
            email = notification.email,
            phoneNumber = notification.phoneNumber,
            message = buildMessage(notification.bookTitle, notification.dueAt)
        )

        client.post()
            .uri(NOTIFICATIONS_PATH)
            .contentType(MediaType.APPLICATION_JSON)
            .bodyValue(dto)
            .retrieve()
            .onStatus({ it.isError }) { resp ->
                resp.bodyToMono(String::class.java)
                    .defaultIfEmpty("")
                    .map { body ->
                        RuntimeException("Notification failed. status=${resp.statusCode().value()} body=$body")
                    }
            }
            .toBodilessEntity()
            .doOnSuccess { resp ->
                println("Notification sent. status=${resp.statusCode.value()}")
            }
            .doOnError { ex ->
                println("Notification failed: ${ex.message}")
            }
            .subscribe()
    }

    private fun buildMessage(bookTitle: String, dueAt: OffsetDateTime): String =
        "You borrowed '$bookTitle'. Please return it until ${dueAt.format(DATE_FORMATTER)}."

    private companion object {
        private val DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy")
        private const val NOTIFICATIONS_PATH = "/api/notifications"
    }
}