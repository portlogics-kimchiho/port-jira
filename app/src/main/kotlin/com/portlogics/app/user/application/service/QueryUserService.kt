package com.portlogics.app.user.application.service

import com.portlogics.app.user.application.dto.view.UserView

interface QueryUserService {
    fun getUserById(id: Long): UserView
}