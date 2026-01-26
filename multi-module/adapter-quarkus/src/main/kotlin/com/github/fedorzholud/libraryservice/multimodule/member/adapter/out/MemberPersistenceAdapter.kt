package com.github.fedorzholud.libraryservice.multimodule.member.adapter.out

import com.github.fedorzholud.libraryservice.multimodule.member.adapter.toDomain
import com.github.fedorzholud.libraryservice.multimodule.member.adapter.toEntity
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members
import com.github.fedorzholud.libraryservice.multimodule.member.domain.Member
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId
import jakarta.enterprise.context.ApplicationScoped
import jakarta.persistence.EntityManager

@ApplicationScoped
internal class MemberPersistenceAdapter(
    private val em: EntityManager
) : Members {

    override fun saveMember(member: Member): Member {
        val entity = member.toEntity()
        return em.merge(entity).toDomain()
    }

    override fun memberById(memberId: MemberId): Member? =
        em.find(MemberEntity::class.java, memberId.value)?.toDomain()
}