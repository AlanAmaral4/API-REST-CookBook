package com.example.cookbookapi.dto

import com.example.cookbookapi.model.Recipe
import com.example.cookbookapi.model.User
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class CreateRecipeRequest(
    @NotBlank
    @Size(max = 100)
    val title: String,

    @NotBlank
    @Size(max = 50)
    val type: String,

    @NotBlank
    @Size(max = 1000)
    val ingredients: String,

    @NotBlank
    @Size(max = 4000)
    val instructions: String,
)

fun CreateRecipeRequest.toEntity(
    author: User
): Recipe {
    val recipe = Recipe(
        title = title,
        type = type,
        ingredients = ingredients,
        instructions = instructions,
        author = author
    )
    return recipe
}