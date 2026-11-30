package com.example.cookbookapi.repository

import com.example.cookbookapi.model.UserRecipe
import org.springframework.data.jpa.repository.JpaRepository

interface UserRecipeRepository : JpaRepository<UserRecipe, Long> {
    fun existsByUserEmailAndRecipeId(email: String, recipeId: Long): Boolean

    fun findAllByUserEmail(email: String): List<UserRecipe>

    fun deleteByUserEmailAndRecipeId(email: String, recipeId: Long)

}