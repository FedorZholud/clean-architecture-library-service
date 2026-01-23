package com.github.fedorzholud.libraryservice.singlemodule.book.application.port.out

import com.github.fedorzholud.libraryservice.singlemodule.book.domain.Book
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId

/**
 * Repository port for accessing and modifying library book aggregates.
 *
 * This interface defines persistence operations required by the application/core
 * without exposing infrastructure details such as JPA, SQL, or data sources.
 * Implementations are provided by outbound adapters in the infrastructure layer.
 */
interface BookRepository {

    /**
     * Persists the given book aggregate.
     *
     * If the book does not yet exist in storage, it will be created.
     * If it already exists (identified by its id), it will be updated.
     *
     * @param book the book aggregate to persist
     * @return the persisted [Book]
     */
    fun saveBook(book: Book): Book

    /**
     * Retrieves a single book aggregate by its identifier.
     *
     * @param bookId the identifier of the book to retrieve
     * @return the [Book] if found, or `null` if no book exists with the given id
     */
    fun bookById(bookId: BookId): Book?
}