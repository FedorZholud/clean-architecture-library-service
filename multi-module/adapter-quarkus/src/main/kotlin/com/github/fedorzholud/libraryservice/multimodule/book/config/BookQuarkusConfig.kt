package com.github.fedorzholud.libraryservice.multimodule.book.config

import com.github.fedorzholud.libraryservice.multimodule.book.application.BookModule
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.`in`.BookFacade
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import jakarta.enterprise.context.ApplicationScoped
import jakarta.transaction.Transactional

@ApplicationScoped
class BookFacadeDelegate(
    books: Books
) {
    val facade: BookFacade = BookModule.bookFacade(books)
}

@ApplicationScoped
@Transactional
class BookFacadeTx(
    delegate: BookFacadeDelegate
) : BookFacade by delegate.facade