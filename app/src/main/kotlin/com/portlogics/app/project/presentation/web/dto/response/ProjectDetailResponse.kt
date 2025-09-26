package com.portlogics.app.project.presentation.web.dto.response

import io.swagger.v3.oas.annotations.media.Schema

data class ProjectDetailResponse (
    @field:Schema(description = "ID of the project")
    val id: Long? = null,
    @field:Schema(description = "Name of the project")
    val name: String,
    @field:Schema(description = "Description of the project")
    val description: String? = null,
)