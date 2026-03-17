package com.example.medi_q.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class PatientDashboardViewModel : ViewModel(){


    var navigateToBooking by mutableStateOf(false)
    var navigateToMyAppointments by mutableStateOf(false)

    fun onBookAppointmentClick() {
        navigateToBooking = true

        println("Navigating to Booking")
    }

    fun onMyAppointmentsClick() {
        navigateToMyAppointments = true

        println("Navigating to My Appointments")
    }


}