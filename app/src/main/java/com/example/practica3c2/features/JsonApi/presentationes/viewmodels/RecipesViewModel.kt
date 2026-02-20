package com.example.practica3c2.features.JsonApi.presentationes.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.practica3c2.features.JsonApi.domain.usecases.GetRecipesUseCase
import com.example.practica3c2.features.JsonApi.presentationes.screens.RecipesUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class RecipesViewModel @Inject constructor(
    private val getRecipesUseCase: GetRecipesUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(RecipesUIState())
    val uiState = _uiState.asStateFlow()

    init {
        loadRecipes()
    }

    private fun loadRecipes(){
        _uiState.update { it.copy(isLoading = true) }

        viewModelScope.launch {
            val result = getRecipesUseCase()
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { list ->
                        currentState.copy(isLoading = false, recipes = list)
                    },
                    onFailure = { error ->
                        currentState.copy(isLoading = false, error = error.message)
                    }
                )
            }
        }
    }
}