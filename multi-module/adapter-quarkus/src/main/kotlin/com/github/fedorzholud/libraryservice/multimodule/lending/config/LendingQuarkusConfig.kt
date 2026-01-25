package com.github.fedorzholud.libraryservice.multimodule.lending.config

import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import com.github.fedorzholud.libraryservice.multimodule.lending.application.LendingModule
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.`in`.LendBookUseCase
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.LendingNotificationPort
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.Loans
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members
import jakarta.enterprise.context.ApplicationScoped
import jakarta.transaction.Transactional

@ApplicationScoped
class LendBookUseCaseDelegate(
    loans: Loans,
    members: Members,
    books: Books,
    notificationPort: LendingNotificationPort
) {
    val useCase: LendBookUseCase = LendingModule.lendBookUseCase(
        loans = loans,
        members = members,
        books = books,
        notificationPort = notificationPort
    )
}

@ApplicationScoped
@Transactional
class LendBookUseCaseTx(
    delegate: LendBookUseCaseDelegate
) : LendBookUseCase by delegate.useCase