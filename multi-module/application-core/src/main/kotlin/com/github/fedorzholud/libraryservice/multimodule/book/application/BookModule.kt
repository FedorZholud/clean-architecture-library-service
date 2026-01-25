package com.github.fedorzholud.libraryservice.multimodule.book.application

import com.github.fedorzholud.libraryservice.multimodule.book.application.port.`in`.BookFacade
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books

object BookModule {

    /**
     * Factory for creating the book application facade.
     *
     * The returned instance is framework-agnostic; transactions and DI are handled by
     * the runtime adapter (Spring/Quarkus).
     */
    fun bookFacade(books: Books): BookFacade =
        BookService(books)
}