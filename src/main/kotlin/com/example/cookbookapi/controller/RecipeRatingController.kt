package com.example.cookbookapi.controller

import com.example.cookbookapi.dto.RateRecipeRequest
import com.example.cookbookapi.service.RecipeRatingService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/recipes")
class RecipeRatingController(
    private val recipeRatingService: RecipeRatingService
) {
    @PutMapping("/{id}/rating")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun rate(
        @AuthenticationPrincipal
        principal: UserDetails,
        @PathVariable("id")
        id: Long,
        @RequestBody
        @Valid
        request: RateRecipeRequest
    ) {
        recipeRatingService.rate(principal.username, id, request.rating)
    }
}
