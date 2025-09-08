package com.portlogics.app.auth.api.response

data class LoginResponse(
    val accessToken: String,
    val tokenType: String = "Bearer",
    val refreshToken: String,
)
