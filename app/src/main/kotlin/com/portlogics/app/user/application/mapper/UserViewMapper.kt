package com.portlogics.app.user.application.mapper

import com.portlogics.app.user.application.dto.view.UserView
import com.portlogics.app.user.domain.User

interface UserViewMapper {
    fun toUserView(user: User): UserView
}