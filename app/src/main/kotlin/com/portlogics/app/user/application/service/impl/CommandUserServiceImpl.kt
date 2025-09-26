package com.portlogics.app.user.application.service.impl

import com.portlogics.app.user.application.service.CommandUserService
import com.portlogics.app.user.infra.db.UserRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class CommandUserServiceImpl(
    private val userRepository: UserRepository
): CommandUserService {
}