package com.example.mealapp.ui.Screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialogDefaults.containerColor
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import com.example.mealapp.ui.componants.MealItem
import com.example.mealapp.util.UiState
import com.example.mealapp.viewmodel.MealViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mealapp.ui.componants.MealCard
import androidx.compose.foundation.layout.Column as Column
import androidx.compose.material3.TopAppBar as TopAppBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MealScreen(viewModel: MealViewModel = viewModel()) {

    val state = viewModel.state

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Meal Categories") }
            )
        }
    ){ padding ->

        when(state) {

            is UiState.Loading -> {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }

            }

            is UiState.success -> {

                LazyColumn(
                    contentPadding = padding
                ) {

                    items(state.data) { category ->

                        MealCard(category)

                    }

                }

            }

            is UiState.Error -> {

                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {

                    Text("Check your internet connection")

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(onClick = { viewModel.getMeals() }) {
                        Text("Retry")
                    }

                }

            }

        }

    }

}