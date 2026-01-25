package com.github.fedorzholud.libraryservice.multimodule.member.adapter.out

import com.github.fedorzholud.libraryservice.multimodule.member.adapter.toDomain
import com.github.fedorzholud.libraryservice.multimodule.member.adapter.toEntity
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members
import com.github.fedorzholud.libraryservice.multimodule.member.domain.Member
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId
import org.springframework.stereotype.Repository

@Repository
internal class MemberPersistenceAdapter(
    private val memberJpaRepository: MemberJpaRepository
) : Members {

    override fun saveMember(member: Member): Member {
        val entity = member.toEntity()
        return memberJpaRepository.save(entity).toDomain()
    }

    override fun memberById(memberId: MemberId): Member? =
        memberJpaRepository.findById(memberId.value)?.toDomain()
}