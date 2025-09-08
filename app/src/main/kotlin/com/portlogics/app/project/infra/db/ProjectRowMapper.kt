package com.portlogics.app.project.infra.db

import com.portlogics.app.project.domain.Project
import org.jetbrains.exposed.v1.core.ResultRow

fun ResultRow.toProject(): Project =
    Project(
        id = this[ProjectsTable.id].value,
        key = this[ProjectsTable.key],
        name = this[ProjectsTable.name],
        description = this[ProjectsTable.description],
        createdAt = this[ProjectsTable.createdAt],
        updatedAt = this[ProjectsTable.updatedAt],
        deletedAt = this[ProjectsTable.deletedAt],
        createdBy = this[ProjectsTable.createdBy],
    )
