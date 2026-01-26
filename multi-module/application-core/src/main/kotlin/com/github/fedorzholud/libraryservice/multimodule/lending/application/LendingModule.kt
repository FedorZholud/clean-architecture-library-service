package com.github.fedorzholud.libraryservice.multimodule.lending.application

import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.`in`.LendBookUseCase
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.Loans
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingNotificationPort
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members

object LendingModule {

    /**
     * Factory for creating the lend book use case.
     *
     * The returned instance is framework-agnostic; transactions and DI are handled by
     * the runtime adapter (Spring/Quarkus).
     */
    fun lendBookUseCase(
        loans: Loans,
        members: Members,
        books: Books,
        notificationPort: LendingNotificationPort
    ): LendBookUseCase =
        LendingService(
            loans = loans,
            members = members,
            books = books,
            lendingNotificationPort = notificationPort
        )
}