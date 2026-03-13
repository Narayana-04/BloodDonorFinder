package com.example.blooddonorfinder.data

data class Donor(
    val name: String = "",
    val bloodGroup: String = "",
    val phone: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val language: String = ""
)