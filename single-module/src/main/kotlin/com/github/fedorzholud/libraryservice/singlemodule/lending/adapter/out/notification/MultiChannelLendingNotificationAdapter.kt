package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingConfirmationNotification
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingNotificationPort
import org.springframework.context.annotation.Profile
import org.springframework.stereotype.Component

@Component
@Profile("!dev")
class MultiChannelLendingNotificationAdapter(
    private val channels: List<LendingNotificationChannel>
) : LendingNotificationPort {

    override fun sendConfirmation(notification: LendingConfirmationNotification) {
        channels.forEach { it.sendConfirmation(notification) }
    }
}