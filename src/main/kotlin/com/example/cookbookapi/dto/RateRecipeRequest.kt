package com.example.cookbookapi.dto

import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min

data class RateRecipeRequest(
    @Min(1)
    @Max(5)
    val rating: Int,
)
