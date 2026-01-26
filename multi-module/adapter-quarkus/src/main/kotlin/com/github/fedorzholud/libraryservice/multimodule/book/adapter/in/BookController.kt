package com.github.fedorzholud.libraryservice.multimodule.book.adapter.`in`

import com.github.fedorzholud.libraryservice.multimodule.book.adapter.toCommand
import com.github.fedorzholud.libraryservice.multimodule.book.adapter.toDto
import com.github.fedorzholud.libraryservice.multimodule.book.application.port.`in`.BookFacade
import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import jakarta.validation.Valid
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import java.net.URI
import java.util.*

@Path("/api/books")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
internal class BookController(
    private val bookFacade: BookFacade
) {

    @POST
    fun createBook(@Valid createBookDto: CreateBookDto): Response {
        val book = bookFacade.createBook(createBookDto.toCommand())
        val location = URI.create("/api/books/${book.id.value}")

        return Response.created(location).entity(book.toDto()).build()
    }

    @GET
    @Path("/{id}")
    fun bookById(@PathParam("id") id: UUID): BookDto =
        bookFacade.bookById(BookId(id)).toDto()
}