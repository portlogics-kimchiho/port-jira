package com.portlogics.app.project.application.service

import com.portlogics.app.project.application.dto.view.ProjectView
import com.portlogics.app.project.domain.Project

interface QueryProjectService {
    fun findAll(): List<ProjectView>

    fun findById(id: Long): ProjectView?
}
