package com.example.cookbookapi.service

import com.example.cookbookapi.exception.ForbiddenException
import com.example.cookbookapi.exception.NotFoundException
import com.example.cookbookapi.model.RecipeRating
import com.example.cookbookapi.repository.RecipeRatingRepository
import com.example.cookbookapi.repository.RecipeRepository
import com.example.cookbookapi.repository.UserRepository
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional(readOnly = true)
class RecipeRatingService(
    private val recipeRatingRepository: RecipeRatingRepository,
    private val recipeRepository: RecipeRepository,
    private val userRepository: UserRepository,
) {
    @Transactional
    fun rate(email: String, recipeId: Long, rating: Int) {
        val recipe = recipeRepository.findByIdOrNull(recipeId)
            ?: throw NotFoundException("Recipe $recipeId not found")

        if (recipe.author.email == email) {
            throw ForbiddenException("You cannot rate your own recipe")
        }

        val existing = recipeRatingRepository.findByUserEmailAndRecipeId(email, recipeId)

        if (existing != null) {
            existing.rating = rating
            return
        }

        val user = userRepository.findByEmail(email)
            ?: error("User not found")

        recipeRatingRepository.save(
            RecipeRating(user = user, recipe = recipe, rating = rating)
        )
    }
}
