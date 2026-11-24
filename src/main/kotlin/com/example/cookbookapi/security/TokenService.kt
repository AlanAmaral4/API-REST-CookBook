package com.example.cookbookapi.security

import io.jsonwebtoken.JwtException
import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.util.Date
import javax.crypto.SecretKey

@Service
class TokenService(
    @Value("\${jwt.secret}")
    private val secret: String
) {
    private val expirationMillis = 60 * 60 * 1000L

    private fun signingKey(): SecretKey {
        return Keys.hmacShaKeyFor(secret.toByteArray(Charsets.UTF_8))
    }

    fun generate(
        email: String
    ): String {
        val now = Date()
        return Jwts.builder()
            .subject(email)
            .issuedAt(now)
            .expiration(Date(now.time + expirationMillis))
            .signWith(signingKey())
            .compact()
    }

    fun validateAndGetSubject(
        token: String
    ): String? {
        return try {
            Jwts.parser()
                .verifyWith(signingKey())
                .build()
                .parseSignedClaims(token)
                .payload
                .subject
        } catch (e: JwtException) {
            null
        }
    }


}