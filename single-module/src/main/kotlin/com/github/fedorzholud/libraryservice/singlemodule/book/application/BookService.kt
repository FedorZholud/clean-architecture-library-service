package com.github.fedorzholud.libraryservice.singlemodule.book.application

import com.github.fedorzholud.libraryservice.singlemodule.book.application.port.`in`.BookFacade
import com.github.fedorzholud.libraryservice.singlemodule.book.application.port.`in`.CreateBookCommand
import com.github.fedorzholud.libraryservice.singlemodule.book.application.port.out.BookRepository
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.Book
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
internal class BookService(
    private val bookRepository: BookRepository,
) : BookFacade {

    override fun createBook(command: CreateBookCommand): Book {
        val book = Book(
            id = BookId(),
            title = command.title,
            isAvailable = true,
        )

        return bookRepository.saveBook(book)
    }

    override fun bookById(bookId: BookId): Book =
        bookRepository.bookById(bookId) ?: throw BookNotFoundException(
            bookId = bookId,
            message = "Book with id: ${bookId.value} could not be found"
        )
}