package com.github.fedorzholud.libraryservice.singlemodule.member.adapter.out

import com.github.fedorzholud.libraryservice.singlemodule.member.adapter.toDomain
import com.github.fedorzholud.libraryservice.singlemodule.member.adapter.toEntity
import com.github.fedorzholud.libraryservice.singlemodule.member.application.port.out.MemberRepository
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.Member
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId
import org.springframework.stereotype.Repository

@Repository
class MemberPersistenceAdapter(
    private val memberJpaRepository: MemberJpaRepository
) : MemberRepository {

    override fun saveMember(member: Member): Member {
        val entity = member.toEntity()
        return memberJpaRepository.save(entity).toDomain()
    }

    override fun memberById(memberId: MemberId): Member? =
        memberJpaRepository.findById(memberId.value)?.toDomain()

}