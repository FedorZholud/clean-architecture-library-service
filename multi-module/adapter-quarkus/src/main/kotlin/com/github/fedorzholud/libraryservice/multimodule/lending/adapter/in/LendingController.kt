package com.github.fedorzholud.libraryservice.multimodule.lending.adapter.`in`

import com.github.fedorzholud.libraryservice.multimodule.lending.adapter.toCommand
import com.github.fedorzholud.libraryservice.multimodule.lending.adapter.toDto
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.`in`.LendBookUseCase
import jakarta.validation.Valid
import jakarta.ws.rs.Consumes
import jakarta.ws.rs.POST
import jakarta.ws.rs.Path
import jakarta.ws.rs.Produces
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import java.net.URI

@Path("/api/lendings")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
internal class LendingController(
    private val lendBookUseCase: LendBookUseCase
) {

    @POST
    fun lendBook(@Valid dto: LendBookRequestDto): Response {
        val loan = lendBookUseCase.lend(dto.toCommand())
        val location = URI.create("/api/lendings/${loan.id.value}")

        return Response.created(location).entity(loan.toDto()).build()
    }
}