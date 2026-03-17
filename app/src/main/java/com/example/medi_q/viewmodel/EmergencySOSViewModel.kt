package com.example.medi_q.viewmodel

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MonitorHeart
import androidx.lifecycle.ViewModel
import com.example.medi_q.data.model.EmergencyContact
import com.example.medi_q.data.model.EmergencySOSEvent
import com.example.medi_q.data.model.EmergencySOSState

class EmergencySOSViewModel : ViewModel() {
    val state = EmergencySOSState(
        contacts = listOf(
            EmergencyContact(
                title = "Emergency Ambulance",
                phone = "108",
                icon = Icons.Default.LocalHospital
            ),
            EmergencyContact(
                title = "Cardiac Emergency",
                phone = "+1234567111",
                icon = Icons.Default.Favorite
            ),
            EmergencyContact(
                title = "Trauma Center",
                phone = "+1234567222",
                icon = Icons.Default.MonitorHeart
            )
        )
    )

    fun onEvent(event: EmergencySOSEvent) {
        when(event) {
            is EmergencySOSEvent.OnCallClick -> {

            }
        }
    }
}