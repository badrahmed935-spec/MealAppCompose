package com.example.mealapp.util

import android.os.Message
import com.example.mealapp.data.model.Category

sealed class UiState {
    object Loading : UiState()
    data class success(val data: List<Category>): UiState()
    data class Error (val message: String): UiState()

}