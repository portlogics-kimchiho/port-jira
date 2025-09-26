package com.portlogics.app.project.presentation.web.mapper.impl

import com.portlogics.app.project.application.dto.view.ProjectView
import com.portlogics.app.project.presentation.web.dto.response.ProjectDetailResponse
import com.portlogics.app.project.presentation.web.mapper.ProjectDetailResponseMapper
import org.springframework.stereotype.Component

@Component
class ProjectDetailResponseMapperImpl: ProjectDetailResponseMapper {
    override fun toProjectResponse(projectView: ProjectView): ProjectDetailResponse {
        return ProjectDetailResponse(
            id = projectView.id,
            name = projectView.name,
            description = projectView.description,
        )
    }
}