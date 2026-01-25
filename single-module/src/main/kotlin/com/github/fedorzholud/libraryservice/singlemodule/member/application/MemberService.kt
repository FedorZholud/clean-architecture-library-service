package com.github.fedorzholud.libraryservice.singlemodule.member.application

import com.github.fedorzholud.libraryservice.singlemodule.member.application.port.`in`.CreateMemberCommand
import com.github.fedorzholud.libraryservice.singlemodule.member.application.port.`in`.MemberFacade
import com.github.fedorzholud.libraryservice.singlemodule.member.application.port.out.MemberRepository
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.Member
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
internal class MemberService(
    private val memberRepository: MemberRepository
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

        return memberRepository.saveMember(member)
    }

    override fun memberById(memberId: MemberId): Member =
        memberRepository.memberById(memberId) ?: throw MemberNotFoundException(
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