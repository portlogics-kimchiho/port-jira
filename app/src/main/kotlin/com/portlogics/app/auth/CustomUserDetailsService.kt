package com.portlogics.app.auth

import com.portlogics.app.user.infra.db.UserRepository
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.security.core.userdetails.UserDetailsService
import org.springframework.stereotype.Service

@Service
class CustomUserDetailsService(
    private val userRepository: UserRepository,
) : UserDetailsService {
    override fun loadUserByUsername(username: String): UserDetails {
        val user =
            userRepository.findByEmail(username)
                ?: throw org.springframework.security.core.userdetails
                    .UsernameNotFoundException("User not found")
        return CustomUserDetails(user)
    }
}
