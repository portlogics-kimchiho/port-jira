package com.portlogics.app.user.domain

import kotlinx.datetime.LocalDateTime

data class User(
    val id: UserId? = null,
    val email: String,
    val name: String,
    val nickname: String,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null,
    val roles: Set<UserRole> = setOf(UserRole.ROLE_USER),
) {
    fun changeNickname(newNickname: String): User = this.copy(nickname = newNickname)
}
