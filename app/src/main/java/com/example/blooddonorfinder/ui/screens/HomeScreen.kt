package com.example.blooddonorfinder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            text = "Hello, Donor!",
            style = MaterialTheme.typography.headlineMedium
        )

        Text("Find or give blood today")

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.error
            ),
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(modifier = Modifier.padding(20.dp)) {

                Text(
                    "Emergency Alert",
                    color = MaterialTheme.colorScheme.onError,
                    style = MaterialTheme.typography.titleLarge
                )

                Text(
                    "Urgent blood needed at City Hospital",
                    color = MaterialTheme.colorScheme.onError
                )

                Spacer(modifier = Modifier.height(10.dp))

                Button(
                    onClick = { navController.navigate("emergency") }
                ) {
                    Text("View Details")
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            Button(onClick = { navController.navigate("register") }) {
                Text("Register Donor")
            }

            Button(onClick = { navController.navigate("search") }) {
                Text("Search Donor")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {

            Button(onClick = { navController.navigate("map") }) {
                Text("Nearby Donors")
            }

            Button(onClick = { navController.navigate("emergency") }) {
                Text("Emergency Request")
            }
        }
    }
}