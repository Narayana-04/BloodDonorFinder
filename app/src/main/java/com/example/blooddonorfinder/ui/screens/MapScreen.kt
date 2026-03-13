package com.example.blooddonorfinder.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import android.annotation.SuppressLint

import com.google.android.gms.maps.model.*
import com.google.maps.android.compose.*

@SuppressLint("MissingPermission")
@Composable
fun MapScreen() {

    val donorLocation = LatLng(12.9716, 77.5946)

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(donorLocation, 12f)
    }

    Box(modifier = Modifier.fillMaxSize()) {

        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState
        ) {

            Marker(
                state = MarkerState(position = donorLocation),
                title = "Donor Location"
            )
        }

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .align(Alignment.TopCenter)
        ) {

            Column(modifier = Modifier.padding(16.dp)) {

                Text(
                    text = "Nearby Donors",
                    style = MaterialTheme.typography.titleLarge
                )

                Text("Showing donors within 5km")

                Spacer(modifier = Modifier.height(10.dp))

                Button(onClick = { }) {
                    Text("Get Directions")
                }
            }
        }
    }
}