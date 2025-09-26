package com.portlogics.app.user.presentation.web.dto.response

import io.swagger.v3.oas.annotations.media.Schema

data class UserResponse (
    @field:Schema(description = "user ID")
    val id: Long?,
    @field:Schema(description = "user name")
    val name: String,
    @field:Schema(description = "user email")
    val email: String,
    @field:Schema(description = "user nickname")
    val nickname: String,
)