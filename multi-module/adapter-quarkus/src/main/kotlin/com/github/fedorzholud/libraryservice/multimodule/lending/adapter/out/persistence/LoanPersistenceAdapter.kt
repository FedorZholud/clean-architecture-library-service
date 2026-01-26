package com.github.fedorzholud.libraryservice.multimodule.lending.adapter.out.persistence

import com.github.fedorzholud.libraryservice.multimodule.book.domain.BookId
import com.github.fedorzholud.libraryservice.multimodule.lending.adapter.toDomain
import com.github.fedorzholud.libraryservice.multimodule.lending.adapter.toEntity
import com.github.fedorzholud.libraryservice.multimodule.lending.application.port.out.Loans
import com.github.fedorzholud.libraryservice.multimodule.lending.domain.Loan
import com.github.fedorzholud.libraryservice.multimodule.member.domain.MemberId
import jakarta.enterprise.context.ApplicationScoped
import jakarta.persistence.EntityManager

@ApplicationScoped
internal class LoanPersistenceAdapter(
    private val em: EntityManager
) : Loans {
    
    override fun save(loan: Loan): Loan {
        val entity = loan.toEntity()
        val managed = em.merge(entity)
        return managed.toDomain()
    }

    override fun activeLoansCountForMember(memberId: MemberId): Int {
        val jpql = """
            select count(l)
            from LoanEntity l
            where l.memberId = :memberId
              and l.returnedAt is null
        """.trimIndent()

        return em.createQuery(jpql, java.lang.Long::class.java)
            .setParameter("memberId", memberId.value)
            .singleResult
            .toInt()
    }

    override fun isActiveLoanForBook(bookId: BookId): Boolean {
        val jpql = """
            select count(l)
            from LoanEntity l
            where l.bookId = :bookId
              and l.returnedAt is null
        """.trimIndent()

        val count = em.createQuery(jpql, java.lang.Long::class.java)
            .setParameter("bookId", bookId.value)
            .singleResult

        return count > 0
    }
}