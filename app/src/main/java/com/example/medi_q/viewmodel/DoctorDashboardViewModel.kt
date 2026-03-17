package com.example.medi_q.viewmodel

import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.medi_q.data.model.DashboardState
import com.example.medi_q.repository.DoctorDashboardRepository

class DoctorDashboardViewModel : ViewModel() {

    private val repository = DoctorDashboardRepository()

    private val _patientList = mutableStateListOf<DashboardState>()
    val patientList: List<DashboardState> get() = _patientList

    var doctorName: String = ""
        private set


    fun fetchDoctorAppointments() {

        repository.fetchDoctorAppointments(

            onDoctorName = { name ->
                doctorName = name
            },

            onDataChange = { list ->
                _patientList.clear()
                _patientList.addAll(list)
            },

            onError = { error ->
                Log.e("DoctorAppointments", "Error fetching appointments", error.toException())
            }
        )
    }
}