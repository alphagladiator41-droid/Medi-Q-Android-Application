package com.example.medi_q.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.medi_q.data.model.ListRenderingPatientData

class PatientListRenderingViewModel : ViewModel() {


    private val _appointments = mutableStateListOf<ListRenderingPatientData>()
    val appointments: List<ListRenderingPatientData> get() = _appointments

    init {
        loadAppointmentsFromFirebase()
    }

    private fun loadAppointmentsFromFirebase() {



    }
}