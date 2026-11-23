package com.example.cookbookapi.security

import com.example.cookbookapi.model.User
import org.springframework.security.core.userdetails.UserDetails

class UserDetailsAdapter(
    private val user: User
) : UserDetails {
    override fun getUsername() = user.email

    override fun getPassword() = user.passwordHash

    override fun getAuthorities() = user.roles
}