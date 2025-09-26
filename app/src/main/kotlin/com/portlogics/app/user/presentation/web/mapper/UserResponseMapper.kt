package com.portlogics.app.user.presentation.web.mapper

import com.portlogics.app.user.application.dto.view.UserView
import com.portlogics.app.user.presentation.web.dto.response.UserResponse

interface UserResponseMapper {
    fun toUserResponse(userView: UserView): UserResponse
}