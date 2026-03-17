package com.example.medi_q.data.model
data class DashboardState(
    val id: String = "",
    val patientName: String = "",
    val patientAge: String = "",
    val timeSlot: String = "",
    val phone: String=""

)
data class Appointment(
    val id: Int,
    val patientInitials: String,
    val patientName: String,
    val patientAge: Int,
    val time: String,
    val status: String // e.g., "Waiting"
)


