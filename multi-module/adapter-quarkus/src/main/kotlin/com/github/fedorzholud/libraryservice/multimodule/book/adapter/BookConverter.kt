package com.github.fedorzholud.libraryservice.multimodule.book.adapter

import com.github.fedorzholud.libraryservice.multimodule.book.adapter.`in`.BookDto
import com.github.fedorzholud.libraryservice.multimodule.book.adapter.`in`.CreateBookDto
import com.github.fedorzholud.libraryservice.multimodule.book.adapter.out.BookEntity
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.`in`.CreateBookCommand
import com.github.fedorzholud.libraryservice.multimodule.book.domain.Book
import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId

internal fun CreateBookDto.toCommand(): CreateBookCommand =
    CreateBookCommand(
        title = title
    )

fun Book.toDto(): BookDto =
    BookDto(
        id = id.value,
        title = title,
        createdAt = createdAt,
    )

fun BookEntity.toDomain(): Book =
    Book(
        id = BookId(id),
        title = title,
        createdAt = createdAt,
    )

internal fun Book.toEntity(): BookEntity =
    BookEntity(
        id = id.value,
        title = title,
        createdAt = createdAt,
    )