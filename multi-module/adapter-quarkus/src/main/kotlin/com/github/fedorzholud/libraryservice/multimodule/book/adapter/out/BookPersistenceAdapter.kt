package com.github.fedorzholud.libraryservice.multimodule.book.adapter.out

import com.github.fedorzholud.libraryservice.multimodule.book.adapter.toDomain
import com.github.fedorzholud.libraryservice.multimodule.book.adapter.toEntity
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import com.github.fedorzholud.libraryservice.multimodule.book.domain.Book
import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import jakarta.enterprise.context.ApplicationScoped
import jakarta.persistence.EntityManager

@ApplicationScoped
internal class BookPersistenceAdapter(
    private val em: EntityManager
) : Books {

    override fun saveBook(book: Book): Book {
        val entity = book.toEntity()
        return em.merge(entity).toDomain()
    }

    override fun bookById(bookId: BookId): Book? =
        em.find(BookEntity::class.java, bookId.value)?.toDomain()

}