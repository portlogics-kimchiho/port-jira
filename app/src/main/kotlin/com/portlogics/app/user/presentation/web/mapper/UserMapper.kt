package com.portlogics.app.user.presentation.web.mapper

import com.portlogics.app.user.application.dto.view.UserView
import com.portlogics.app.user.presentation.web.dto.request.UserResponse

interface UserMapper {
    fun toUserResponses(userView: UserView): UserResponse
}