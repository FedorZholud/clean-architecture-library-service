package com.github.fedorzholud.libraryservice.multimodule.lending.adapter.out.persistence

import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.multimodule.lending.adapter.toDomain
import com.github.fedorzholud.libraryservice.multimodule.lending.adapter.toEntity
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.Loans
import com.github.fedorzholud.libraryservice.multimodule.lending.domain.Loan
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId
import org.springframework.stereotype.Repository

@Repository
internal class LoanPersistenceAdapter(
    private val loanJpaRepository: LoanJpaRepository
) : Loans {

    override fun save(loan: Loan): Loan {
        val entity = loan.toEntity()
        return loanJpaRepository.save(entity).toDomain()
    }

    override fun activeLoansCountForMember(memberId: MemberId): Int =
        loanJpaRepository.countByMemberIdAndReturnedAtIsNull(memberId.value)

    override fun isActiveLoanForBook(bookId: BookId): Boolean =
        loanJpaRepository.existsByBookIdAndReturnedAtIsNull(bookId.value)
}