package com.github.fedorzholud.libraryservice.multimodule.member.application

import com.github.fedorzholud.libraryservice.multimodule.member.application.port.`in`.CreateMemberCommand
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.`in`.MemberFacade
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members
import com.github.fedorzholud.libraryservice.multimodule.member.domain.Member
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberNotFoundException

internal class MemberService(
    private val members: Members
) : MemberFacade {

    override fun createMember(command: CreateMemberCommand): Member {
        val memberId = MemberId()
        val member = Member(
            id = memberId,
            membershipNumber = membershipNumberFromId(memberId),
            firstName = command.firstName,
            lastName = command.lastName,
            email = command.email,
            phoneNumber = command.phoneNumber,
            isActive = true
        )

        return members.saveMember(member)
    }

    override fun memberById(memberId: MemberId): Member =
        members.memberById(memberId) ?: throw MemberNotFoundException(
            memberId = memberId,
            message = "Member with id: ${memberId.value} could not be found"
        )

    private fun membershipNumberFromId(memberId: MemberId): String =
        MEMBERSHIP_NUMBER_PREFIX +
                memberId.value.toString().replace("-", "").take(8).uppercase()

    companion object {
        private const val MEMBERSHIP_NUMBER_PREFIX = "LIB-"
    }
}