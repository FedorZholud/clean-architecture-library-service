package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.notification

import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LendingConfirmationNotification

interface LendingNotificationChannel {
    fun sendConfirmation(notification: LendingConfirmationNotification)
}