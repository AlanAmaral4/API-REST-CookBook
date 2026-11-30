package com.example.cookbookapi.service


import com.example.cookbookapi.dto.RecipeResponse
import com.example.cookbookapi.dto.toResponse
import com.example.cookbookapi.exception.NotFoundException
import com.example.cookbookapi.model.UserRecipe
import com.example.cookbookapi.repository.RecipeRepository
import com.example.cookbookapi.repository.UserRecipeRepository
import com.example.cookbookapi.repository.UserRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class UserRecipeService(
    private val userRecipeRepository: UserRecipeRepository,
    private val recipeRepository: RecipeRepository,
    private val userRepository: UserRepository,
) {
    @Transactional
    fun favorite(email: String, recipeId: Long) {
        val recipe = recipeRepository.findByIdOrNull(recipeId)
            ?: throw NotFoundException("Recipe $recipeId not found")

        if (userRecipeRepository.existsByUserEmailAndRecipeId(email, recipeId)) return

        val user = userRepository.findByEmail(email)
            ?: error("User not found")

        userRecipeRepository.save(
            UserRecipe(user = user, recipe = recipe)
        )
    }

    @Transactional
    fun unfavorite(email: String, recipeId: Long) {
        if (!recipeRepository.existsById(recipeId)) {
            throw NotFoundException("Recipe $recipeId not found")
        }
        userRecipeRepository.deleteByUserEmailAndRecipeId(email, recipeId)
    }

    fun findFavorites(email: String): List<RecipeResponse> {
        val favorites = userRecipeRepository.findAllByUserEmail(email)
        return favorites.map { it.recipe.toResponse() }
    }
}