package com.example.cookbookapi.dto

import com.example.cookbookapi.model.Recipe
import java.time.LocalDateTime

data class RecipeResponse(
    val id: Long,
    val title: String,
    val type: String,
    val ingredients: String,
    val instructions: String,
    val createdAt: LocalDateTime,
    val authorId: Long,
    val authorName: String,
    val averageRating: Double?,
    val ratingCount: Int,
)

fun Recipe.toResponse(): RecipeResponse {
    val ratingValues = ratings.map { it.rating }

    val recipeResponse = RecipeResponse(
        id = requireNotNull(id),
        title = this.title,
        type = this.type,
        ingredients = this.ingredients,
        instructions = this.instructions,
        createdAt = this.createdAt,
        authorId = requireNotNull(author.id),
        authorName = author.name,
        averageRating = if (ratingValues.isEmpty()) null else ratingValues.average(),
        ratingCount = ratingValues.size,
    )
    return recipeResponse
}