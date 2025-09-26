package com.portlogics.app.user.application.dto.view

import com.portlogics.app.user.domain.User

data class UserView (
    val id: Long,
    val name: String,
    val email: String,
    val nickname: String,
){
    companion object {
        fun from(user: User): UserView {
            if (user.id == null) {
                throw IllegalArgumentException("User ID cannot be null")
            }
            return UserView(
                id = user.id,
                name = user.name,
                email = user.email,
                nickname = user.nickname,
            )
        }
    }
}