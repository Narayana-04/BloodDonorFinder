package com.example.blooddonorfinder.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.blooddonorfinder.ui.screens.*

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(navController, startDestination = "login") {

        composable("login") {

            LoginScreen(navController)

        }

        composable("registerUser") {

            RegisterUserScreen(navController)

        }

        composable("home") {

            HomeScreen(navController)

        }


    }
}