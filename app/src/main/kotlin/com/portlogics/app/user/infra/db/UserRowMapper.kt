package com.portlogics.app.user.infra.db

import com.portlogics.app.user.domain.User
import org.jetbrains.exposed.v1.core.ResultRow

fun ResultRow.toUser(roles: Set<String>): User =
    User(
        id = this[UsersTable.id],
        email = this[UsersTable.email],
        name = this[UsersTable.name],
        nickname = this[UsersTable.nickname],
        createdAt = this[UsersTable.createdAt],
        updatedAt = this[UsersTable.updatedAt],
        roles = roles,
    )
