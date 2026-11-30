package com.example.cookbookapi.repository

import com.example.cookbookapi.model.RecipeRating
import org.springframework.data.jpa.repository.JpaRepository

interface RecipeRatingRepository : JpaRepository<RecipeRating, Long> {
    fun findByUserEmailAndRecipeId(email: String, recipeId: Long): RecipeRating?
}
