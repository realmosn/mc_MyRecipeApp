package com.example.myrecipeapp

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() { // Pass information from Data side to the UI side

    private val _categoryState = mutableStateOf(RecipeState()) // Triggers UI Changes
    val categoriesState: State<RecipeState> = _categoryState // Expose it to outside

    init {
        fetchCategories()
    }

    private fun fetchCategories() { // Loads as MainView loads
        viewModelScope.launch { // Launch a Coroutine
            try {
                val response = recipeService.getCategories()
                _categoryState.value = _categoryState.value.copy( // State is immutable therefore copy
                    list = response.categories,
                    loading = false,
                    error = null
                )
            } catch (e: Exception) {
                _categoryState.value = _categoryState.value.copy(
                    loading = false,
                    error = "Error fetching categories ${e.message}"
                )
            }
        }
    }

    data class RecipeState(
        val loading: Boolean = true,
        val list: List<Category> = emptyList(),
        val error: String? = null
    )
}