package com.github.fedorzholud.libraryservice.multimodule.member.adapter.`in`

import com.github.fedorzholud.libraryservice.multimodule.member.adapter.toCommand
import com.github.fedorzholud.libraryservice.multimodule.member.adapter.toMemberDto
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.`in`.MemberFacade
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId
import jakarta.validation.Valid
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import jakarta.ws.rs.core.Response
import java.net.URI
import java.util.*

@Path("/api/members")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
internal class MemberController(
    private val memberFacade: MemberFacade
) {

    @POST
    fun createMember(@Valid createMemberDto: CreateMemberDto): Response {
        val member = memberFacade.createMember(createMemberDto.toCommand())
        val location = URI.create("/api/members/${member.id.value}")

        return Response.created(location).entity(member.toMemberDto()).build()
    }

    @GET
    @Path("/{id}")
    fun memberById(@PathParam("id") id: UUID): MemberDto =
        memberFacade.memberById(MemberId(id)).toMemberDto()
}