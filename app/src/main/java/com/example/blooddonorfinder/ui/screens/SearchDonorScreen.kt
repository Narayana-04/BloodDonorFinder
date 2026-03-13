package com.example.blooddonorfinder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.firestore.FirebaseFirestore

data class Donor(
    val name:String="",
    val bloodGroup:String="",
    val phone:String="",
    val location:String=""
)

@Composable
fun SearchDonorScreen() {

    val db = FirebaseFirestore.getInstance()

    var donors by remember { mutableStateOf(listOf<Donor>()) }
    var searchText by remember { mutableStateOf("") }

    // Load donors once
    LaunchedEffect(true) {

        db.collection("donors")
            .get()
            .addOnSuccessListener { result ->

                donors = result.documents.map {

                    Donor(
                        it.getString("name") ?: "",
                        it.getString("bloodGroup") ?: "",
                        it.getString("phone") ?: "",
                        it.getString("location") ?: ""
                    )
                }
            }
    }

    val filteredDonors = donors.filter {

        it.name.contains(searchText, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        Text(
            "Find Donors",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = searchText,
            onValueChange = { searchText = it },
            label = { Text("Search Donor Name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            items(filteredDonors) { donor ->

                DonorCard(donor)
            }
        }
    }
}

@Composable
fun DonorCard(donor: Donor){

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ){

        Column(modifier = Modifier.padding(16.dp)){

            Text(donor.name, fontWeight = FontWeight.Bold)

            Text("Blood Group: ${donor.bloodGroup}")

            Text("Phone: ${donor.phone}")

            Text("Location: ${donor.location}")
        }
    }
}