package com.portlogics.app.project.infra.db

import com.portlogics.app.project.domain.Project

interface ProjectRepository {
    fun findAll(): List<Project>

    fun findProjectById(id: Long): Project?

    fun save(project: Project): Project
}
