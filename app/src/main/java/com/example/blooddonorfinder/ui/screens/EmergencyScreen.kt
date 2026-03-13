package com.example.blooddonorfinder.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.platform.LocalContext
import com.google.firebase.firestore.FirebaseFirestore
import android.telephony.SmsManager
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext



@Composable
fun EmergencyScreen(){
    val context = LocalContext.current
    var bloodGroup by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(20.dp)) {

        Text("Emergency Request")

        Spacer(modifier = Modifier.height(20.dp))

        TextField(
            value = bloodGroup,
            onValueChange = { bloodGroup = it },
            label = { Text("Required Blood Group") }
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {

                val message = "Emergency! Blood needed immediately. Please contact hospital."

                val phoneNumber = "9876543210"

                try {

                    val smsManager = SmsManager.getDefault()
                    smsManager.sendTextMessage(phoneNumber,null,message,null,null)

                    Toast.makeText(context,"Emergency SMS Sent",Toast.LENGTH_LONG).show()

                } catch (e: Exception) {

                    Toast.makeText(context,"SMS Failed",Toast.LENGTH_LONG).show()

                }

            }
        ) {
            Text("Send Emergency Alert")
        }

    }
}