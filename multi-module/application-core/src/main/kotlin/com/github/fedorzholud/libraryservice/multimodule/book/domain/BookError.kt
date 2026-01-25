package com.github.fedorzholud.libraryservice.multimodule.book.domain

class BookNotFoundException(
    val bookId: BookId,
    message: String? = null
) : NoSuchElementException(message)