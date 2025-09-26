package com.portlogics.app.user.presentation.web.mapper.impl

import com.portlogics.app.user.application.dto.view.UserView
import com.portlogics.app.user.presentation.web.mapper.UserResponseMapper
import com.portlogics.app.user.presentation.web.dto.response.UserResponse
import org.springframework.stereotype.Component

@Component
class UserResponseMapperImpl : UserResponseMapper {
    override fun toUserResponse(userView: UserView): UserResponse {
        return UserResponse(
            id = userView.id,
            name = userView.name,
            email = userView.email,
            nickname = userView.nickname,
        )
    }
}