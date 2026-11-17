package com.example.cookbookapi.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size

data class UpdateRecipeRequest(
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