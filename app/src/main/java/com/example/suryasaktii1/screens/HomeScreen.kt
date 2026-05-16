package com.example.suryasaktii1.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text("SURYA SHAKTI DASHBOARD")

        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = { navController.navigate("battery") }) {
            Text("Battery")
        }

        Button(onClick = { navController.navigate("generation") }) {
            Text("Generation")
        }

        Button(onClick = { navController.navigate("consumption") }) {
            Text("Consumption")
        }

        Button(onClick = { navController.navigate("ai") }) {
            Text("AI Suggestions")
        }

        Button(onClick = { navController.navigate("savings") }) {
            Text("Savings")
        }

        Button(onClick = { navController.navigate("weather") }) {
            Text("Weather")
        }

        Button(onClick = { navController.navigate("settings") }) {
            Text("Settings")
        }
    }
}