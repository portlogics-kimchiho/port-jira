package com.portlogics.app.project.presentation.web.controller

import com.portlogics.app.project.application.service.QueryProjectService
import com.portlogics.app.project.presentation.web.dto.response.ProjectDetailResponse
import com.portlogics.app.project.presentation.web.dto.response.ProjectSummaryResponse
import com.portlogics.app.project.presentation.web.mapper.ProjectDetailResponseMapper
import com.portlogics.app.project.presentation.web.mapper.ProjectSummaryResponseMapper
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/projects")
class ProjectController(
    private val queryProjectService: QueryProjectService,
    private val projectDetailResponseMapper: ProjectDetailResponseMapper,
    private val projectSummaryResponseMapper: ProjectSummaryResponseMapper
) {
    @GetMapping("/")
    fun getProjects(): ResponseEntity<List<ProjectSummaryResponse>> {
        val projects = queryProjectService.findAll()
        val response = projects.map { projectSummaryResponseMapper.toProjectSummaryResponse(it) }
        return ResponseEntity.ok().body(response)
    }

    @GetMapping("/{id}")
    fun getProjectById(
        @PathVariable id: Long,
    ): ResponseEntity<ProjectDetailResponse> {
        val project = queryProjectService.findById(id) ?: throw IllegalArgumentException("Project id is invalid.")
        val response = projectDetailResponseMapper.toProjectResponse(project)
        return ResponseEntity.ok().body(response)
    }
}
