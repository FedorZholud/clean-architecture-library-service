package com.github.fedorzholud.libraryservice.multimodule.book.config

import com.github.fedorzholud.libraryservice.multimodule.book.application.BookModule
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.`in`.BookFacade
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.out.Books
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.transaction.annotation.Transactional

@Configuration
class BookSpringConfig {

    @Bean
    @Transactional
    fun bookFacade(books: Books): BookFacade =
        BookModule.bookFacade(books)
}