package com.example.blooddonorfinder

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent

import androidx.compose.runtime.*

import com.example.blooddonorfinder.navigation.AppNavigation

import com.example.blooddonorfinder.ui.screens.HomeScreen

import androidx.compose.ui.tooling.preview.Preview


class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            AppNavigation()

        }
    }
}
@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    val navController = androidx.navigation.compose.rememberNavController()
    HomeScreen(navController)
}