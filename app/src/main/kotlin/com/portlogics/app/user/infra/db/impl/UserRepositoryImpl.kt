package com.portlogics.app.user.infra.db.impl

import com.portlogics.app.user.domain.User
import com.portlogics.app.user.infra.db.UserRepository
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Transactional
@Repository
class UserRepositoryImpl : UserRepository {
    override fun save(user: User): User {
        TODO("Not yet implemented")
    }

    override fun findById(id: Long): User? {
        TODO("Not yet implemented")
    }

    override fun findByEmail(email: String): User? {
        TODO("Not yet implemented")
    }

    override fun existsByEmail(email: String): Boolean {
        TODO("Not yet implemented")
    }

    override fun existsByNickname(nickname: String): Boolean {
        TODO("Not yet implemented")
    }
}
