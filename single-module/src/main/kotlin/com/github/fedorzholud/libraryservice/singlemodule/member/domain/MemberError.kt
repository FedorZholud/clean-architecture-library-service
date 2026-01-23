package com.github.fedorzholud.libraryservice.singlemodule.member.domain

class MemberNotFoundException(
    val memberId: MemberId,
    message: String? = null
) : NoSuchElementException(message)