package com.portlogics.app.user.presentation.web.controller

import com.portlogics.app.user.application.service.CommandUserService
import com.portlogics.app.user.application.service.QueryUserService
import com.portlogics.app.user.presentation.web.dto.request.UserResponse
import com.portlogics.app.user.presentation.web.mapper.UserMapper
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

@RestController
@RequestMapping("/api/users")
class UserController(
    private val commandUserService: CommandUserService,
    private val queryUserService: QueryUserService,
    private val userMapper: UserMapper,
) {
    @GetMapping("/{userId}")
    fun getUserById(
        @PathVariable(required = true) userId: Long
    ): ResponseEntity<UserResponse> {
        val query = queryUserService.getUserById(userId)
        val response = userMapper.toUserResponses(query)
        return ResponseEntity.ok().body(response)
    }
}