package com.example.frontend_hospital.data

// Mismo formato que el JSON que envía y recibe el back-end
data class Nurse(
    val id: Int = 0,
    val full_name: String = "",
    val user_name: String = "",
    val password: String = ""
)
