package com.github.fedorzholud.libraryservice.multimodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingNotificationPort
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Component
@Profile("dev")
internal class LoggingLendingNotificationAdapter : LendingNotificationPort {
    override fun sendConfirmation(notification: LendingConfirmationNotification) {
        println("DEV notification: $notification")
    }
}