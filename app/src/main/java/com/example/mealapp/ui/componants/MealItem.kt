package com.example.mealapp.ui.componants

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import coil.compose.AsyncImage
import com.example.mealapp.data.model.Category

@Composable
fun MealItem (meal : Category){
    Row {
        AsyncImage(
            model =meal.strCategoryThumb,
            contentDescription = meal.strCategory
        )
        Text(text =meal.strCategory )
    }
}