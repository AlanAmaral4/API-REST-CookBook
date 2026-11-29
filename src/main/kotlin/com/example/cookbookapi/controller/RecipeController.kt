package com.example.cookbookapi.controller

import com.example.cookbookapi.dto.CreateRecipeRequest
import com.example.cookbookapi.dto.RecipeResponse
import com.example.cookbookapi.dto.UpdateRecipeRequest
import com.example.cookbookapi.service.RecipeService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.security.access.prepost.PreAuthorize
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.ResponseStatus
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.util.UriComponentsBuilder

@RestController
@RequestMapping("/recipes")
class RecipeController(
    private val recipeService: RecipeService
) {

    @GetMapping
    fun findAll(): List<RecipeResponse> {
        return recipeService.findAll()
    }

    @GetMapping("/{id}")
    fun findById(
        @PathVariable("id")
        id: Long
    ): RecipeResponse {
        return recipeService.findById(id)
    }

    @PostMapping
    fun create(
        @AuthenticationPrincipal
        principal: UserDetails,
        @RequestBody
        @Valid
        request: CreateRecipeRequest,
        uriBuilder: UriComponentsBuilder
    ): ResponseEntity<RecipeResponse> {
        val created = recipeService.create(request, principal.username)
        val location = uriBuilder.path("/recipes/{id}").buildAndExpand(created.id).toUri()
        return ResponseEntity.created(location).body(created)
    }

    @PreAuthorize("hasRole('ADMIN') or @recipeSecurity.isAuthor(#id, authentication)")
    @PutMapping("/{id}")
    fun update(
        @PathVariable("id")
        id: Long,
        @RequestBody
        @Valid
        request: UpdateRecipeRequest
    ): RecipeResponse {
        val updated = recipeService.update(id, request)
        return updated
    }

    @PreAuthorize("hasRole('ADMIN') or @recipeSecurity.isAuthor(#id, authentication)")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    fun delete(
        @PathVariable("id")
        id: Long
    ) {
        recipeService.delete(id)
    }
}