package com.portlogics.app.auth.application.service.impl

import com.portlogics.app.auth.application.service.CustomUserDetails
import com.portlogics.app.user.infra.db.UserRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class CustomUserDetailsServiceImpl(
    private val userRepository: UserRepository,
) : UserDetailsService {
    override fun loadUserByUsername(username: String): UserDetails {
        val user =
            userRepository.findByEmail(username)
                ?: throw UsernameNotFoundException("User not found")
        return CustomUserDetails(user)
    }
}
