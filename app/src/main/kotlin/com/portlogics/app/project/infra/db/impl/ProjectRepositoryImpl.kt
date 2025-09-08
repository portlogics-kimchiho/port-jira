package com.portlogics.app.project.infra.db.impl

import com.portlogics.app.project.domain.Project
import com.portlogics.app.project.infra.db.ProjectRepository
import com.portlogics.app.project.infra.db.ProjectsTable
import com.portlogics.app.project.infra.db.toProject
import org.jetbrains.exposed.v1.core.SqlExpressionBuilder.eq
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.springframework.stereotype.Repository

@Repository
class ProjectRepositoryImpl : ProjectRepository {
    override fun findAll(): List<Project> =
        ProjectsTable
            .selectAll()
            .toList()
            .map { it.toProject() }

    override fun findProjectById(id: Long): Project? {
        return ProjectsTable
            .selectAll()
            .where(ProjectsTable.id.eq(id))
            .toList()
            .firstOrNull()
            ?.toProject()
            ?.let { return it }
    }
}
