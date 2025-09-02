package com.portlogics.app.user.infra.db

import org.jetbrains.exposed.v1.core.dao.id.LongIdTable
import org.jetbrains.exposed.v1.datetime.CurrentDateTime
import org.jetbrains.exposed.v1.datetime.datetime

object UsersTable : LongIdTable("users") {
    val email = varchar("email", 255).uniqueIndex()
    val name = varchar("name", 100)
    val nickname = varchar("nickname", 100).uniqueIndex()
    val createdAt =
        datetime("created_at").defaultExpression(CurrentDateTime)
    val updatedAt =
        datetime("updated_at").defaultExpression(CurrentDateTime)
}
