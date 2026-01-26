package com.github.fedorzholud.libraryservice.multimodule.lending.domain

import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId
import java.lang.IllegalStateException

class LendingLimitExceededException(
    val memberId: MemberId,
    message: String? = null
) : IllegalStateException(message)

class BookNotAvailableException(
    val bookId: BookId,
    message: String? = null
) : IllegalStateException(message)