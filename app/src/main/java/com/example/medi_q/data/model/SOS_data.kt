package com.example.medi_q.data.model

import androidx.compose.ui.graphics.vector.ImageVector

data class EmergencySOSState(
    val contacts: List<EmergencyContact> = emptyList()
)
data class EmergencyContact(
    val title: String,
    val phone: String,
    val icon: ImageVector
)
sealed class EmergencySOSEvent {
    data class OnCallClick(val number: String) : EmergencySOSEvent()
}