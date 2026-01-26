package com.github.fedorzholud.libraryservice.multimodule.member.application

import com.github.fedorzholud.libraryservice.multimodule.member.application.port.`in`.MemberFacade
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members

object MemberModule {

    /**
     * Factory method for creating the member application facade (inbound port implementation).
     *
     * The returned instance is framework-agnostic; transactions and DI are handled by
     * the runtime adapter (Spring/Quarkus).
     */
    fun memberFacade(members: Members): MemberFacade =
        MemberService(members)
}