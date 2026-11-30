package com.example.cookbookapi.controller

import com.example.cookbookapi.dto.RecipeResponse
import com.example.cookbookapi.service.UserRecipeService
import org.springframework.http.HttpStatus
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/recipes")
class UserRecipeController(
    private val userRecipeService: UserRecipeService
) {
    @PutMapping("/{id}/favorite")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun favorite(
        @AuthenticationPrincipal
        principal: UserDetails,
        @PathVariable("id")
        id: Long
    ) {
        userRecipeService.favorite(principal.username, id)
    }

    @DeleteMapping("/{id}/favorite")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun unfavorite(
        @AuthenticationPrincipal
        principal: UserDetails,
        @PathVariable("id")
        id: Long
    ) {
        userRecipeService.unfavorite(principal.username, id)
    }

    @GetMapping("/favorites")
    fun findFavorites(
        @AuthenticationPrincipal
        principal: UserDetails
    ): List<RecipeResponse> {
        return userRecipeService.findFavorites(principal.username)
    }
}