package com.portlogics.app.project.application.impl

import com.portlogics.app.project.application.ProjectService
import com.portlogics.app.project.domain.Project
import com.portlogics.app.project.infra.db.ProjectRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class ProjectServiceImpl(
    private val projectRepository: ProjectRepository,
) : ProjectService {
    override fun findAll(): List<Project> = projectRepository.findAll()

    override fun findById(id: Long): Project? = projectRepository.findProjectById(id)
}
