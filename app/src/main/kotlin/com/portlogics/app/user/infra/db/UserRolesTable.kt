package com.portlogics.app.user.infra.db

import com.portlogics.app.user.domain.UserRole
import org.jetbrains.exposed.v1.core.ReferenceOption
import org.jetbrains.exposed.v1.core.dao.id.CompositeIdTable
import org.jetbrains.exposed.v1.datetime.CurrentDateTime
import org.jetbrains.exposed.v1.datetime.datetime

object UserRolesTable : CompositeIdTable("user_roles") {
    val userId =
        long("user_id")
            .references(UsersTable.id, onUpdate = ReferenceOption.CASCADE, onDelete = ReferenceOption.CASCADE)
    val role = enumerationByName("role", 20, UserRole::class)
    val createdAt = datetime("created_at").defaultExpression(CurrentDateTime)

    override val primaryKey = PrimaryKey(userId, role)
}
