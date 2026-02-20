package com.example.practica3c2.features.JsonApi.data.datasource.remote.api
import retrofit2.http.GET
import retrofit2.http.POST
import com.example.practica3c2.features.JsonApi.data.datasource.remote.models.RecipeSearchResponseDto


interface SpoonacularApi {
    @GET("recipes/complexSearch")
    suspend fun getRecipes(): RecipeSearchResponseDto
}