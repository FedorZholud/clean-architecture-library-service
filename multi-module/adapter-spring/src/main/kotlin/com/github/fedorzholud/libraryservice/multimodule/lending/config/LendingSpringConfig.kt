package com.github.fedorzholud.libraryservice.multimodule.lending.config

import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import com.github.fedorzholud.libraryservice.multimodule.lending.application.LendingModule
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.`in`.LendBookUseCase
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingNotificationPort
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.Loans
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.transaction.annotation.Transactional

@Configuration
class LendingSpringConfig {

    @Bean
    @Transactional
    fun lendBookUseCase(
        loans: Loans,
        members: Members,
        books: Books,
        notificationPort: LendingNotificationPort
    ): LendBookUseCase = LendingModule.lendBookUseCase(
        loans = loans,
        members = members,
        books = books,
        notificationPort = notificationPort
    )
}