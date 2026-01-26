package com.github.fedorzholud.libraryservice.multimodule.book.adapter.out

import com.github.fedorzholud.libraryservice.multimodule.book.adapter.toDomain
import com.github.fedorzholud.libraryservice.multimodule.book.adapter.toEntity
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import com.github.fedorzholud.libraryservice.multimodule.book.domain.Book
import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import org.springframework.stereotype.Repository

@Repository
internal class BookPersistenceAdapter(
    private val bookJpaRepository: BookJpaRepository
) : Books {

    override fun saveBook(book: Book): Book {
        val entity = book.toEntity()
        return bookJpaRepository.save(entity).toDomain()
    }

    override fun bookById(bookId: BookId): Book? =
        bookJpaRepository.findById(bookId.value)?.toDomain()

}