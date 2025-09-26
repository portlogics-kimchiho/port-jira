package com.portlogics.app.project.application.mapper.impl

import com.portlogics.app.project.application.dto.view.ProjectView
import com.portlogics.app.project.application.mapper.ProjectViewMapper
import com.portlogics.app.project.domain.Project
import org.springframework.stereotype.Component

@Component
class ProjectViewMapperImpl: ProjectViewMapper {
    override fun toProjectView(project: Project): ProjectView {
        return ProjectView(
            id = project.id?.value,
            name = project.name,
            description = project.description,
        )
    }
}