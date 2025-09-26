package com.portlogics.app.project.presentation.web.mapper

import com.portlogics.app.project.application.dto.view.ProjectView
import com.portlogics.app.project.presentation.web.dto.response.ProjectDetailResponse

interface ProjectDetailResponseMapper {
    fun toProjectResponse(projectView: ProjectView): ProjectDetailResponse
}