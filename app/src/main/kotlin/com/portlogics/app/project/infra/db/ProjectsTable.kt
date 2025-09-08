package com.portlogics.app.project.infra.db

import org.jetbrains.exposed.v1.core.dao.id.LongIdTable
import org.jetbrains.exposed.v1.datetime.CurrentDateTime
import org.jetbrains.exposed.v1.datetime.datetime

object ProjectsTable : LongIdTable("projects") {
    val key = varchar("key", 10).uniqueIndex()
    val name = varchar("name", 255).uniqueIndex()
    val description = varchar("description", 1000).nullable()
    val createdBy = long("created_by").nullable()
    val createdAt =
        datetime("created_at").defaultExpression(CurrentDateTime)
    val updatedAt =
        datetime("updated_at").defaultExpression(CurrentDateTime)
    val deletedAt = datetime("deleted_at").nullable()
}
