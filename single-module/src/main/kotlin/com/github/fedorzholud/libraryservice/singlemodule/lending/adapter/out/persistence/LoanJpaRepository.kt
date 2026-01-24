package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.persistence

import org.springframework.data.repository.Repository
import java.util.*

interface LoanJpaRepository : Repository<LoanEntity, UUID> {

    fun save(entity: LoanEntity): LoanEntity

    fun countByMemberIdAndReturnedAtIsNull(memberId: UUID): Int

    fun existsByBookIdAndReturnedAtIsNull(bookId: UUID): Boolean
}