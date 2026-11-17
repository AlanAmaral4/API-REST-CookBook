package com.example.cookbookapi.repository

import com.example.cookbookapi.model.Recipe
import org.springframework.data.jpa.repository.JpaRepository

interface RecipeRepository : JpaRepository<Recipe, Long> {
}