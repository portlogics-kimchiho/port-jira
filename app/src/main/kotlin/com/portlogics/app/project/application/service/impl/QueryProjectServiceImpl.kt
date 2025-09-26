package com.portlogics.app.project.application.service.impl

import com.portlogics.app.project.application.dto.view.ProjectView
import com.portlogics.app.project.application.mapper.ProjectViewMapper
import com.portlogics.app.project.application.service.QueryProjectService
import com.portlogics.app.project.domain.Project
import com.portlogics.app.project.infra.db.ProjectRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class QueryProjectServiceImpl(
    private val projectRepository: ProjectRepository,
    private val projectViewMapper: ProjectViewMapper
) : QueryProjectService {
    override fun findAll(): List<ProjectView> = projectRepository.findAll().map {
        projectViewMapper.toProjectView(it)
    }

    override fun findById(id: Long): ProjectView?  {
        val project = projectRepository.findProjectById(id) ?: throw IllegalArgumentException("Project id is invalid.")
        return projectViewMapper.toProjectView(project)
    }
}
