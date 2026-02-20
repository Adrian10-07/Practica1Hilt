package com.example.practica3c2.features.JsonApi.data.datasource.remote.models

data class RecipeSearchResponseDto(
    val results: List<RecipeDto>,
    val offset: Int,
    val number: Int,
    val totalResults: Int
)

data class RecipeDto(
    val id: Int,
    val title: String,
    val image: String
)
