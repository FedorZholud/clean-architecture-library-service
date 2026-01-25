package com.github.fedorzholud.libraryservice.singlemodule.member.application.port.out

import com.github.fedorzholud.libraryservice.singlemodule.member.domain.Member
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId

/**
 * Repository port for accessing and modifying library member aggregates.
 *
 * This interface defines persistence operations required by the application/core
 * without exposing infrastructure details such as JPA, SQL, or data sources.
 * Implementations are provided by outbound adapters in the infrastructure layer.
 */
interface MemberRepository {

    /**
     * Persists the given member aggregate.
     *
     * If the member does not yet exist in storage, it will be created.
     * If it already exists (identified by its id), it will be updated.
     *
     * @param member the member aggregate to persist
     * @return the persisted [Member]
     */
    fun saveMember(member: Member): Member

    /**
     * Retrieves a single member aggregate by its identifier.
     *
     * @param memberId the identifier of the member to retrieve
     * @return the [Member] if found, or `null` if no member exists with the given id
     */
    fun memberById(memberId: MemberId): Member?
}