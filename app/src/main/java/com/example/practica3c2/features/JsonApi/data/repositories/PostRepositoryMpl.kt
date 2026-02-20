package com.example.practica3c2.features.JsonApi.data.repositories

import android.util.Log
import com.example.practica3c2.features.JsonApi.data.datasource.remote.api.SpoonacularApi
import com.example.practica3c2.features.JsonApi.data.datasource.remote.mapper.toDomain
import com.example.practica3c2.features.JsonApi.domain.repositories.RecipeRepository
import com.example.practica3c2.features.JsonApi.domain.entities.Recipe
import javax.inject.Inject

class RecipeRepositoryImpl @Inject constructor(
    private val api: SpoonacularApi
) : RecipeRepository {

    override suspend fun getRecipes(): List<Recipe> {
        val response = api.getRecipes()
        Log.d("SpoonacularApi", response.toString())
        // Accedemos a response.results en lugar de iterar la respuesta directamente
        return response.results.map { it.toDomain() }
    }
}