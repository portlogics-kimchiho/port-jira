package com.portlogics.app.project.api.controller

import com.portlogics.app.project.application.ProjectService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/projects")
class ProjectController(
    private val projectService: ProjectService,
) {
    @GetMapping("/")
    fun getProjects() = projectService.findAll()

    @GetMapping("/{id}")
    fun getProjectById(
        @PathVariable id: Long,
    ) = projectService.findById(id)
}
