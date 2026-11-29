package com.example.cookbookapi.security

import com.example.cookbookapi.repository.RecipeRepository
import org.springframework.security.core.Authentication
import org.springframework.stereotype.Component

@Component("recipeSecurity")
class RecipeSecurity(
    private val recipeRepository: RecipeRepository
) {
    fun isAuthor(id: Long, authentication: Authentication): Boolean {
        if (!recipeRepository.existsById(id)) {
            return true
        }
        return recipeRepository.existsByIdAndAuthorEmail(id, authentication.name)
    }
}