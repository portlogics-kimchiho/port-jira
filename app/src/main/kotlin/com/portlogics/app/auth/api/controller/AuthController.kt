package com.portlogics.app.auth.api.controller

import com.portlogics.app.auth.api.request.LoginRequest
import com.portlogics.app.auth.api.response.LoginResponse
import com.portlogics.app.auth.application.service.impl.CustomUserDetailsServiceImpl
import com.portlogics.app.auth.infra.config.JwtTokenProvider
import com.portlogics.app.user.domain.UserRole
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.core.userdetails.UsernameNotFoundException
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val userDetailsService: CustomUserDetailsServiceImpl,
    private val jwtTokenProvider: JwtTokenProvider,
) {
    @PostMapping("/login")
    fun login(
        @RequestBody req: LoginRequest,
    ): ResponseEntity<LoginResponse> {
        val user =
            try {
                userDetailsService.loadUserByUsername(req.username)
            } catch (e: UsernameNotFoundException) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()
            }

        val accessToken =
            jwtTokenProvider.createAccessToken(
                subject = user.username,
                roles = user.authorities.map { UserRole.valueOf(it.toString()) }.toSet(),
            )
        val refreshToken =
            jwtTokenProvider.createRefreshToken(
                subject = user.username,
                roles = user.authorities.map { UserRole.valueOf(it.toString()) }.toSet(),
            )

        return ResponseEntity.ok(
            LoginResponse(
                accessToken = accessToken,
                refreshToken = refreshToken,
            ),
        )
    }
}
