package com.github.fedorzholud.libraryservice.singlemodule.member.application.port.`in`

import com.github.fedorzholud.libraryservice.singlemodule.member.domain.Member
import com.github.fedorzholud.libraryservice.singlemodule.member.domain.MemberId

/**
 * Application service (facade) exposing simple CRUD-style operations
 * for managing library members.
 *
 * This interface represents the entry point to the members application layer
 * and is used by external adapters (e.g. REST controllers, messaging, CLI)
 * to execute member-related operations.
 *
 * Simple create/read/update/delete operations are grouped in this facade
 * for pragmatic reasons. More complex business workflows and rules
 * are implemented as dedicated use case classes.
 *
 * Following the Dependency Inversion Principle, external layers depend on this
 * abstraction rather than on concrete implementations or infrastructure details.
 */
interface MemberFacade {

    /**
     * Creates a new member using the provided command.
     *
     * @param command [CreateMemberCommand] - the data required to create a new member
     * @return the created domain [Member]
     */
    fun createMember(command: CreateMemberCommand): Member

    /**
     * Retrieves a member by its unique identifier.
     *
     * @param memberId [MemberId] - the identifier of the member to retrieve
     * @return the matching [Member] aggregate
     * @throws MemberNotFoundException if no item exists with the given identifier
     */
    fun memberById(memberId: MemberId): Member
}

/**
 * Command object carrying the data required to create a new [Member].
 *
 * This object belongs to the application layer and is independent of
 * transport-specific concerns such as JSON serialization or validation.
 */
data class CreateMemberCommand(
    val firstName: String,
    val lastName: String,
    val email: String,
    val phoneNumber: String? = null,
)