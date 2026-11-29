package com.example.cookbookapi.repository

import com.example.cookbookapi.model.Recipe
import org.springframework.data.jpa.repository.JpaRepository

interface RecipeRepository : JpaRepository<Recipe, Long> {
    fun existsByIdAndAuthorEmail(id: Long, email: String): Boolean
}