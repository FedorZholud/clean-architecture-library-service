package com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.out.persistence

import com.github.fedorzholud.libraryservice.singlemodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.toDomain
import com.github.fedorzholud.libraryservice.singlemodule.lending.adapter.toEntity
import com.github.fedorzholud.libraryservice.singlemodule.lending.application.port.out.LoanRepository
import com.github.fedorzholud.libraryservice.singlemodule.lending.domain.Loan
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId
import org.springframework.stereotype.Repository

@Repository
internal class LoanPersistenceAdapter(
    private val loanJpaRepository: LoanJpaRepository
) : LoanRepository {

    override fun save(loan: Loan): Loan {
        val entity = loan.toEntity()
        return loanJpaRepository.save(entity).toDomain()
    }

    override fun activeLoansCountForMember(memberId: MemberId): Int =
        loanJpaRepository.countByMemberIdAndReturnedAtIsNull(memberId.value)

    override fun isBookLend(bookId: BookId): Boolean =
        loanJpaRepository.existsByBookIdAndReturnedAtIsNull(bookId.value)
}