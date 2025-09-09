package com.portlogics.app.user.infra.db

import com.portlogics.app.user.domain.User

interface UserRepository {
    fun save(user: User): User

    fun findById(id: Long): User?

    fun findByEmail(email: String): User?

    fun existsByNickname(nickname: String): Boolean
}
