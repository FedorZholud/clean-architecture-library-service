package com.github.fedorzholud.libraryservice.multimodule.member.domain

class MemberNotFoundException(
    val memberId: MemberId,
    message: String? = null
) : NoSuchElementException(message)