package com.example.suryasaktii1.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.suryasaktii1.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        startDestination = "splash",
        navController = navController
    ) {

        composable("splash") {
            SplashScreen(navController)
        }

        composable("login") {
            LoginScreen(navController)
        }


    }
}