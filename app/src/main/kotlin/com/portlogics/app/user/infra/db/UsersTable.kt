package com.portlogics.app.user.infra.db

import org.jetbrains.exposed.v1.core.Table
import org.jetbrains.exposed.v1.datetime.CurrentDateTime
import org.jetbrains.exposed.v1.datetime.datetime

object UsersTable : Table("users") {
    val id = long("id").autoIncrement()
    val email = varchar("email", 255).uniqueIndex()
    val name = varchar("name", 100)
    val nickname = varchar("nickname", 100).uniqueIndex()
    val createdAt =
        datetime("created_at").defaultExpression(CurrentDateTime)
    val updatedAt =
        datetime("updated_at").defaultExpression(CurrentDateTime)

    override val primaryKey = PrimaryKey(id)
}
