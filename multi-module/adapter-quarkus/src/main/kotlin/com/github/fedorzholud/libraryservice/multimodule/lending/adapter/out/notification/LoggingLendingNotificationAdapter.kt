package com.github.fedorzholud.libraryservice.multimodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingNotificationPort
import io.quarkus.arc.profile.IfBuildProfile
import jakarta.enterprise.context.ApplicationScoped

@ApplicationScoped
@IfBuildProfile("dev")
internal class LoggingLendingNotificationAdapter : LendingNotificationPort {
    override fun sendConfirmation(notification: LendingConfirmationNotification) {
        println("DEV notification: $notification")
    }
}