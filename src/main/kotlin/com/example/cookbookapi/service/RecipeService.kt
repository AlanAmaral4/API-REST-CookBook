package com.example.cookbookapi.service

import com.example.cookbookapi.dto.CreateRecipeRequest
import com.example.cookbookapi.dto.RecipeResponse
import com.example.cookbookapi.dto.UpdateRecipeRequest
import com.example.cookbookapi.dto.toEntity
import com.example.cookbookapi.dto.toResponse
import com.example.cookbookapi.exception.NotFoundException
import com.example.cookbookapi.model.Recipe
import com.example.cookbookapi.repository.RecipeRepository
import com.example.cookbookapi.repository.UserRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class RecipeService(
    private val recipeRepository: RecipeRepository,
    private val userRepository: UserRepository,
) {
    private fun getEntity(id: Long): Recipe {
        val recipe = recipeRepository.findByIdOrNull(id)
            ?: throw NotFoundException("Recipe $id not found")

        return recipe
    }

    fun findAll(): List<RecipeResponse> {
        val recipes = recipeRepository.findAll()
        return recipes.map { it.toResponse() }
    }

    fun findById(id: Long): RecipeResponse {
        val recipe = getEntity(id)
        return recipe.toResponse()
    }

    @Transactional
    fun create(
        request: CreateRecipeRequest,
        authorEmail: String
    ): RecipeResponse {
        val author = userRepository.findByEmail(authorEmail)
            ?: error("Author not found")

        val recipe = recipeRepository.save(request.toEntity(author))

        return recipe.toResponse()
    }

    @Transactional
    fun update(
        id: Long,
        request: UpdateRecipeRequest
    ): RecipeResponse {
        val recipe = getEntity(id)

        recipe.apply {
            title = request.title
            type = request.type
            ingredients = request.ingredients
            instructions = request.instructions
        }

        return recipe.toResponse()
    }

    @Transactional
    fun delete(id: Long) {
        if (!recipeRepository.existsById(id)) {
            throw NotFoundException("Recipe $id not found")
        }

        recipeRepository.deleteById(id)
    }
}