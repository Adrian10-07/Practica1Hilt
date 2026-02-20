package com.example.practica3c2.features.JsonApi.presentationes.screens

import com.example.practica3c2.features.JsonApi.domain.entities.Recipe

data class RecipesUIState (
    val isLoading: Boolean = false,
    val recipes: List<Recipe> = emptyList(),
    val error: String? = null,
    val isRefreshing: Boolean = false
)
