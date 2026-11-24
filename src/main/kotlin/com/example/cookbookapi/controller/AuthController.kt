package com.example.cookbookapi.controller

import com.example.cookbookapi.dto.LoginRequest
import com.example.cookbookapi.dto.LoginResponse
import com.example.cookbookapi.security.TokenService
import jakarta.validation.Valid
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class AuthController(
    private val authenticationManager: AuthenticationManager,
    private val tokenService: TokenService,
) {
    @PostMapping("/login")
    fun login(
        @RequestBody
        @Valid
        request: LoginRequest
    ): LoginResponse {
        val authToken = UsernamePasswordAuthenticationToken(
            request.email,
            request.password
        )
        val authentication = authenticationManager.authenticate(authToken)
        val token = tokenService.generate(authentication.name)
        return LoginResponse(token)
    }
}