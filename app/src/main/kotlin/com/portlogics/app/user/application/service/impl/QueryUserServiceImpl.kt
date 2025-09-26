package com.portlogics.app.user.application.service.impl

import com.portlogics.app.user.application.dto.view.UserView
import com.portlogics.app.user.application.mapper.UserViewMapper
import com.portlogics.app.user.application.service.QueryUserService
import com.portlogics.app.user.infra.db.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class QueryUserServiceImpl(
    private val userRepository: UserRepository,
    private val userViewMapper: UserViewMapper,
): QueryUserService {
    override fun getUserById(id: Long): UserView {
        val user = userRepository.findById(id) ?: throw IllegalArgumentException("User not found")
        return userViewMapper.toUserView(user)
    }
}