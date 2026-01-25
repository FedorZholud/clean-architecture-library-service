package com.github.fedorzholud.libraryservice.singlemodule.lending.domain

import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId
import java.lang.IllegalStateException

class LendingLimitExceededException(
    val memberId: MemberId,
    message: String? = null
) : IllegalStateException(message)

class BookNotAvailableException(
    val bookId: BookId,
    message: String? = null
) : IllegalStateException(message)