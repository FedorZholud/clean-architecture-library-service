package com.github.fedorzholud.libraryservice.singlemodule.book.domain

class BookNotFoundException(
    val bookId: BookId,
    message: String? = null
) : NoSuchElementException(message)