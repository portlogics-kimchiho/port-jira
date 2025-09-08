package com.portlogics.app.auth.application.service

import com.portlogics.app.user.domain.User
import org.springframework.security.core.GrantedAuthority
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.userdetails.UserDetails

class CustomUserDetails(
    private val user: User,
) : UserDetails {
    override fun getUsername() = user.email

    override fun getPassword() = ""

    override fun getAuthorities(): MutableCollection<out GrantedAuthority> =
        user.roles
            .map {
                SimpleGrantedAuthority(it.toString())
            }.toMutableList()

    override fun isAccountNonExpired() = true

    override fun isAccountNonLocked() = true

    override fun isCredentialsNonExpired() = true

    override fun isEnabled() = true

    fun domainUser() = user
}
