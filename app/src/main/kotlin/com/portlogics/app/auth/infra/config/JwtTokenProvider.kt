package com.portlogics.app.auth.infra.config

import com.portlogics.app.user.domain.UserRole
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.SignatureAlgorithm
import io.jsonwebtoken.security.Keys
import java.util.Date
import javax.crypto.SecretKey

class JwtTokenProvider(
    secret: String,
    private val accessTokenValidityMs: Long = 1000L * 60 * 30, // 30분
    private val refreshTokenValidityMs: Long = 1000L * 60 * 60 * 24 * 7, // 7일
) {
    private val key: SecretKey = Keys.hmacShaKeyFor(secret.toByteArray())

    fun createAccessToken(
        subject: String,
        roles: Set<UserRole>,
    ): String = createToken(subject, roles, accessTokenValidityMs)

    fun createRefreshToken(
        subject: String,
        roles: Set<UserRole>,
    ): String = createToken(subject, roles, refreshTokenValidityMs)

    private fun createToken(
        subject: String,
        roles: Set<UserRole>,
        validityMs: Long,
    ): String {
        val now = Date()
        val expiry = Date(now.time + validityMs)
        return Jwts
            .builder()
            .setSubject(subject)
            .claim("roles", roles.joinToString(","))
            .setIssuedAt(now)
            .setExpiration(expiry)
            .signWith(key, SignatureAlgorithm.HS256)
            .compact()
    }

    fun getSubject(token: String): String =
        Jwts
            .parserBuilder()
            .setSigningKey(key)
            .build()
            .parseClaimsJws(token)
            .body.subject

    fun getRoles(token: String): Set<UserRole> {
        val s =
            Jwts
                .parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .body["roles"] as? String ?: ""
        return s
            .split(",")
            .filter { it.isNotBlank() }
            .map { UserRole.valueOf(it) }
            .toSet()
    }
}
