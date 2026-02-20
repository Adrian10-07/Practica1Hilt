package com.example.practica3c2.features.JsonApi.domain.usecases
import com.example.practica3c2.features.JsonApi.domain.entities.Recipe
import com.example.practica3c2.features.JsonApi.domain.repositories.RecipeRepository
import javax.inject.Inject


class GetRecipesUseCase @Inject constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(): Result<List<Recipe>> {
        return try {
            val recipes = repository.getRecipes()

            val filteredRecipes = recipes.filter { it.title.isNotBlank() }

            if (filteredRecipes.isEmpty()) {
                Result.failure(Exception("No se encontraron recetas válidas"))
            } else {
                Result.success(filteredRecipes)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}