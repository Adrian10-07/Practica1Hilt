package com.example.practica3c2.features.JsonApi.domain.repositories
import com.example.practica3c2.features.JsonApi.domain.entities.Recipe
interface RecipeRepository {
    suspend fun getRecipes(): List<Recipe>
}