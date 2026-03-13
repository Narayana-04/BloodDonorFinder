package com.example.blooddonorfinder.repository

import com.example.blooddonorfinder.data.Donor
import com.google.firebase.firestore.FirebaseFirestore

class FirebaseRepository {

    private val db = FirebaseFirestore.getInstance()

    fun addDonor(donor: Donor) {

        db.collection("donors")
            .add(donor)
            .addOnSuccessListener {
                println("Donor added successfully")
            }
            .addOnFailureListener {
                println("Error adding donor")
            }
    }
}
