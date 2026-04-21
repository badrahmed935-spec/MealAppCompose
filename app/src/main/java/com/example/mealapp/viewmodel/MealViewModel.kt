package com.example.mealapp.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mealapp.data.network.RetrofitClient
import com.example.mealapp.util.UiState
import kotlinx.coroutines.launch

class MealViewModel : ViewModel() {
    var state by mutableStateOf<UiState>(UiState.Loading)
        private set
    init {
        getMeals()
    }
    fun getMeals (){
        viewModelScope.launch {
            try {
                val response = RetrofitClient.apiService.getCategories()
                state= UiState.success(response.categories)
            }catch (e: Exception){
                state= UiState.Error("Error loading data")
            }
        }
    }
}