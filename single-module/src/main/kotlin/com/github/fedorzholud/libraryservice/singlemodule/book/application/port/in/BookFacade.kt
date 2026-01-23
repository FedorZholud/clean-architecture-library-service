package com.github.fedorzholud.libraryservice.singlemodule.book.application.port.`in`

import com.github.fedorzholud.libraryservice.singlemodule.book.domain.Book
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId

/**
 * Application service (facade) exposing simple CRUD-style operations
 * for managing library books.
 *
 * This interface represents the entry point to the books application layer
 * and is used by external adapters (e.g. REST controllers, messaging, CLI)
 * to execute book-related operations.
 *
 * Simple create/read/update/delete operations are grouped in this facade
 * for pragmatic reasons. More complex business workflows and rules
 * are implemented as dedicated use case classes.
 *
 * Following the Dependency Inversion Principle, external layers depend on this
 * abstraction rather than on concrete implementations or infrastructure details.
 */
interface BookFacade {

    /**
     * Creates a new book using the provided command.
     *
     * @param command [CreateBookCommand] - the data required to create a new book
     * @return the created domain [Book]
     */
    fun createBook(command: CreateBookCommand): Book

    /**
     * Retrieves a book by its unique identifier.
     *
     * @param bookId [BookId] - the identifier of the book to retrieve
     * @return the matching [Book] aggregate
     * @throws BookNotFoundException if no item exists with the given identifier
     */
    fun bookById(bookId: BookId): Book
}

/**
 * Command object carrying the data required to create a new [Book].
 *
 * This object belongs to the application layer and is independent of
 * transport-specific concerns such as JSON serialization or validation.
 */
data class CreateBookCommand(
    val title: String,
)