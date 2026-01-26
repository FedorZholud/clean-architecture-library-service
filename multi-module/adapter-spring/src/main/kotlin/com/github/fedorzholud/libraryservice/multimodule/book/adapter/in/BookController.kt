package com.github.fedorzholud.libraryservice.multimodule.book.adapter.`in`

import com.github.fedorzholud.libraryservice.multimodule.book.adapter.toCommand
import com.github.fedorzholud.libraryservice.multimodule.book.adapter.toDto
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.`in`.BookFacade
import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.servlet.support.ServletUriComponentsBuilder
import java.util.*

@RestController
@RequestMapping("/api/books")
internal class BookController(
    private val bookFacade: BookFacade
) {

    @PostMapping
    fun createBook(@Valid @RequestBody createBookDto: CreateBookDto): ResponseEntity<BookDto> {
        val book = bookFacade.createBook(createBookDto.toCommand())
        val location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(book.id.value)
            .toUri()

        return ResponseEntity.created(location).body(book.toDto())
    }

    @GetMapping("/{id}")
    fun bookById(@PathVariable(value = "id", required = true) id: UUID): BookDto =
        bookFacade.bookById(BookId(id)).toDto()
}