package com.github.fedorzholud.libraryservice.multimodule.member.adapter.`in`

import com.github.fedorzholud.libraryservice.multimodule.member.adapter.toCommand
import com.github.fedorzholud.libraryservice.multimodule.member.adapter.toMemberDto
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.`in`.MemberFacade
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.servlet.support.ServletUriComponentsBuilder
import java.util.*

@RestController
@RequestMapping("/api/members")
internal class MemberController(
    private val memberFacade: MemberFacade
) {

    @PostMapping
    fun createMember(@Valid @RequestBody createMemberDto: CreateMemberDto): ResponseEntity<MemberDto> {
        val member = memberFacade.createMember(createMemberDto.toCommand())
        val location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(member.id.value)
            .toUri()

        return ResponseEntity.created(location).body(member.toMemberDto())
    }

    @GetMapping("/{id}")
    fun memberById(@PathVariable(value = "id", required = true) id: UUID): MemberDto =
        memberFacade.memberById(MemberId(id)).toMemberDto()
}