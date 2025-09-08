package com.portlogics.app.project.application

import com.portlogics.app.project.domain.Project

interface ProjectService {
    fun findAll(): List<Project>

    fun findById(id: Long): Project?
}
