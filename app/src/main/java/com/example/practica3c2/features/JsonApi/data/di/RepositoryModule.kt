package com.example.practica3c2.features.JsonApi.data.di

import com.example.practica3c2.features.JsonApi.data.repositories.RecipeRepositoryImpl
import com.example.practica3c2.features.JsonApi.domain.repositories.RecipeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    abstract fun bindRecipeRepository(
        recipeRepositoryImpl: RecipeRepositoryImpl
    ): RecipeRepository
}