package com.github.fedorzholud.libraryservice.singlemodule.member.adapter

import com.github.fedorzholud.libraryservice.singlemodule.member.adapter.`in`.CreateMemberDto
import com.github.fedorzholud.libraryservice.singlemodule.member.adapter.`in`.MemberDto
import com.github.fedorzholud.libraryservice.singlemodule.member.adapter.out.MemberEntity
import com.github.fedorzholud.libraryservice.singlemodule.member.application.port.`in`.CreateMemberCommand
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.Member
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId

fun CreateMemberDto.toCommand(): CreateMemberCommand =
    CreateMemberCommand(
        firstName = firstName,
        lastName = lastName,
        email = email,
        phoneNumber = phoneNumber,
    )

fun Member.toMemberDto(): MemberDto =
    MemberDto(
        id = id.value,
        membershipNumber = membershipNumber,
        firstName = firstName,
        lastName = lastName,
        email = email,
        phoneNumber = phoneNumber,
        isActive = isActive,
        inactiveFrom = inactiveFrom,
        createdAt = createdAt,
    )

fun MemberEntity.toDomain(): Member =
    Member(
        id = MemberId(id),
        membershipNumber = membershipNumber,
        firstName = firstName,
        lastName = lastName,
        email = email,
        phoneNumber = phoneNumber,
        isActive = isActive,
        inactiveFrom = inactiveFrom,
        createdAt = createdAt,
    )

fun Member.toEntity(): MemberEntity =
    MemberEntity(
        id = id.value,
        membershipNumber = membershipNumber,
        firstName = firstName,
        lastName = lastName,
        email = email,
        phoneNumber = phoneNumber,
        isActive = isActive,
        inactiveFrom = inactiveFrom,
        createdAt = createdAt,
    )