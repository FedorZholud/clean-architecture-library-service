package com.github.fedorzholud.libraryservice.multimodule.book.adapter.out

import org.springframework.data.repository.Repository
import java.util.*

interface BookJpaRepository : Repository<BookEntity, UUID> {

    fun save(bookEntity: BookEntity): BookEntity

    fun findById(id: UUID): BookEntity?
}