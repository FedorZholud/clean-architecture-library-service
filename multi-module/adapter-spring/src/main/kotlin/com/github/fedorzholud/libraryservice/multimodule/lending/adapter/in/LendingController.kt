package com.github.fedorzholud.libraryservice.multimodule.lending.adapter.`in`

import com.github.fedorzholud.libraryservice.multimodule.lending.adapter.toCommand
import com.github.fedorzholud.libraryservice.multimodule.lending.adapter.toDto
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.`in`.LendBookUseCase
import jakarta.validation.Valid
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.servlet.support.ServletUriComponentsBuilder

@RestController
@RequestMapping("/api/lendings")
internal class LendingController(
    private val lendBookUseCase: LendBookUseCase
) {

    @PostMapping
    fun lendBook(@Valid @RequestBody dto: LendBookRequestDto): ResponseEntity<LoanDto> {
        val loan = lendBookUseCase.lend(dto.toCommand())

        val location = ServletUriComponentsBuilder
            .fromCurrentRequest()
            .path("/{id}")
            .buildAndExpand(loan.id.value)
            .toUri()

        return ResponseEntity.created(location).body(loan.toDto())
    }
}