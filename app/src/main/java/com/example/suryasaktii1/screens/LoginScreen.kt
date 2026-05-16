package com.example.suryasaktii1.screens

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.navigation.NavController

@Composable
fun LoginScreen(navController: NavController) {

    Column {

        Text("Login Screen")

        Button(onClick = {
            navController.navigate("main")
        }) {
            Text("Login")
        }
    }
}