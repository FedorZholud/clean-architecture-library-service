package com.github.fedorzholud.libraryservice.singlemodule.book.adapter.out

import com.github.fedorzholud.libraryservice.singlemodule.book.adapter.toDomain
import com.github.fedorzholud.libraryservice.singlemodule.book.adapter.toEntity
import com.github.fedorzholud.libraryservice.singlemodule.book.application.port.out.BookRepository
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.Book
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import org.springframework.stereotype.Repository

@Repository
class BookPersistenceAdapter(
    private val bookJpaRepository: BookJpaRepository
) : BookRepository {

    override fun saveBook(book: Book): Book {
        val entity = book.toEntity()
        return bookJpaRepository.save(entity).toDomain()
    }

    override fun bookById(bookId: BookId): Book? =
        bookJpaRepository.findById(bookId.value)?.toDomain()

}