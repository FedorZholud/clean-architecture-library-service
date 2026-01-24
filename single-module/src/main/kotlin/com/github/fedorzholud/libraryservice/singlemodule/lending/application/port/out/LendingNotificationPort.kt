package com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out

import java.time.OffsetDateTime

/**
 * Outbound port for delivering lending-related notifications.
 *
 * This port represents a secondary (outgoing) dependency of the lending
 * application core. It defines *what* kind of notification needs to be sent,
 * but deliberately hides *how* the notification is delivered.
 *
 * Concrete implementations may send notifications via different channels,
 * such as email, SMS, HTTP calls to an external notification service,
 * or asynchronous messaging systems (e.g. Kafka).
 *
 * The lending use case depends only on this abstraction, which allows
 * notification mechanisms to evolve independently from the business logic.
 */
interface LendingNotificationPort {

    /**
     * Sends a confirmation notification for a successful lending operation.
     *
     * @param notification [LendingConfirmationNotification] containing
     * the data required to notify the member about the lending,
     * such as contact information and due date.
     */
    fun sendConfirmation(notification: LendingConfirmationNotification)
}

/**
 * Message object representing a confirmation of a successful lending.
 *
 * This data class is a simple, immutable payload that contains all information
 * required to deliver a lending confirmation to a member.
 *
 * It is intentionally free of any transport- or framework-specific concerns
 * and can be reused across different notification adapters.
 */
data class LendingConfirmationNotification(
    val email: String,
    val phoneNumber: String? = null,
    val bookTitle: String,
    val dueAt: OffsetDateTime,
)