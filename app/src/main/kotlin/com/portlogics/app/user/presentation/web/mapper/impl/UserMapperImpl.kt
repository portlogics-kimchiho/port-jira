package com.portlogics.app.user.presentation.web.mapper.impl

import com.portlogics.app.user.application.dto.view.UserView
import com.portlogics.app.user.presentation.web.mapper.UserMapper
import com.portlogics.app.user.presentation.web.dto.request.UserResponse
import org.springframework.stereotype.Component

@Component
class UserMapperImpl : UserMapper {
    override fun toUserResponses(userView: UserView): UserResponse {
        return UserResponse(
            id = userView.id,
            name = userView.name,
            email = userView.email,
            nickname = userView.nickname,
        )
    }
}