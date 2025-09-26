package com.portlogics.app.project.presentation.web.mapper.impl

import com.portlogics.app.project.application.dto.view.ProjectView
import com.portlogics.app.project.presentation.web.dto.response.ProjectSummaryResponse
import com.portlogics.app.project.presentation.web.mapper.ProjectSummaryResponseMapper
import org.springframework.stereotype.Component

@Component
class ProjectSummaryResponseMapperImpl: ProjectSummaryResponseMapper {
    override fun toProjectSummaryResponse(projectView: ProjectView): ProjectSummaryResponse {
        return ProjectSummaryResponse(
            id = projectView.id,
            name = projectView.name,
        )
    }
}