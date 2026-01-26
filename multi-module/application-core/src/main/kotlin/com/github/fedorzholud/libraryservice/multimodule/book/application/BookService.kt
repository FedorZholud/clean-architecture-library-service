package com.github.fedorzholud.libraryservice.multimodule.book.application

import com.github.fedorzholud.libraryservice.multimodule.book.application.port.`in`.BookFacade
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.`in`.CreateBookCommand
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import com.github.fedorzholud.libraryservice.multimodule.book.domain.Book
import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookNotFoundException

internal class BookService(
    private val books: Books,
) : BookFacade {

    override fun createBook(command: CreateBookCommand): Book {
        val book = Book(
            id = BookId(),
            title = command.title,
        )

        return books.saveBook(book)
    }

    override fun bookById(bookId: BookId): Book =
        books.bookById(bookId) ?: throw BookNotFoundException(
            bookId = bookId,
            message = "Book with id: ${bookId.value} could not be found"
        )
}