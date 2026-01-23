package com.github.fedorzholud.libraryservice.singlemodule.book.adapter

import com.github.fedorzholud.libraryservice.singlemodule.book.adapter.`in`.BookDto
import com.github.fedorzholud.libraryservice.singlemodule.book.adapter.`in`.CreateBookDto
import com.github.fedorzholud.libraryservice.singlemodule.book.adapter.out.BookEntity
import com.github.fedorzholud.libraryservice.singlemodule.book.application.port.`in`.CreateBookCommand
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.Book
import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId

internal fun CreateBookDto.toCommand(): CreateBookCommand =
    CreateBookCommand(
        title = title
    )

fun Book.toDto(): BookDto =
    BookDto(
        id = id.value,
        title = title,
        isAvailable = isAvailable,
        createdAt = createdAt,
    )

fun BookEntity.toDomain(): Book =
    Book(
        id = BookId(id),
        title = title,
        isAvailable = isAvailable,
        createdAt = createdAt,
    )

internal fun Book.toEntity(): BookEntity =
    BookEntity(
        id = id.value,
        title = title,
        isAvailable = isAvailable,
        createdAt = createdAt,
    )