package com.portlogics.app.project.application.mapper

import com.portlogics.app.project.application.dto.view.ProjectView
import com.portlogics.app.project.domain.Project

interface ProjectViewMapper {
    fun toProjectView(project: Project): ProjectView
}