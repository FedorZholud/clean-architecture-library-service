package com.github.fedorzholud.libraryservice.multimodule.member.config

import com.github.fedorzholud.libraryservice.multimodule.member.application.MemberModule
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.`in`.MemberFacade
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members
import jakarta.enterprise.context.ApplicationScoped
import jakarta.transaction.Transactional


@ApplicationScoped
class MemberFacadeDelegate(
    members: Members
) {
    val facade: MemberFacade = MemberModule.memberFacade(members)
}

@ApplicationScoped
@Transactional
class MemberFacadeTx(
    delegate: MemberFacadeDelegate
) : MemberFacade by delegate.facade