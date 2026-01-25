package com.github.fedorzholud.libraryservice.singlemodule.member.adapter.out

import org.springframework.data.repository.Repository
import java.util.*

interface MemberJpaRepository : Repository<MemberEntity, UUID> {

    fun save(memberEntity: MemberEntity): MemberEntity

    fun findById(id: UUID): MemberEntity?
}