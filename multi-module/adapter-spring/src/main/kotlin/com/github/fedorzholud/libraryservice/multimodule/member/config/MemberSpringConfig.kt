package com.github.fedorzholud.libraryservice.multimodule.member.config

import com.github.fedorzholud.libraryservice.multimodule.member.application.MemberModule
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.`in`.MemberFacade
import com.github.fedorzholud.libraryservice.multimodule.member.application.port.out.Members
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.transaction.annotation.Transactional

@Configuration
class MemberSpringConfig {

    @Bean
    @Transactional
    fun memberFacade(members: Members): MemberFacade =
        MemberModule.memberFacade(members)
}