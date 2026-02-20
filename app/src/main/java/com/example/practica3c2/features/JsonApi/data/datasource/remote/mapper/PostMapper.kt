package com.example.practica3c2.features.JsonApi.data.datasource.remote.mapper
import com.example.practica3c2.features.JsonApi.data.datasource.remote.models.RecipeDto
import com.example.practica3c2.features.JsonApi.domain.entities.Recipe


fun RecipeDto.toDomain(): Recipe {
    return Recipe(
        id = this.id,
        title = this.title,
        image = this.image
    )
}