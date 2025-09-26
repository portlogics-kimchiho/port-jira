package com.portlogics.app.user.application.mapper.impl

import com.portlogics.app.user.application.dto.view.UserView
import com.portlogics.app.user.application.mapper.UserViewMapper
import com.portlogics.app.user.domain.User
import org.springframework.stereotype.Component

@Component
class UserViewMapperImpl: UserViewMapper {
    override fun toUserView(user: User): UserView {
        return UserView(
            id = user.id?.value,
            name = user.name,
            email = user.email,
            nickname = user.nickname,
        )
    }

}