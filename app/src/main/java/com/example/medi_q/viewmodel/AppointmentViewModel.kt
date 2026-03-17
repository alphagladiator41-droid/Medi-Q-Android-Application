package com.example.medi_q.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.medi_q.data.model.AppointmentData

import com.example.medi_q.repository.AppointmentRepository

class AppointmentViewModel : ViewModel() {

    private val repository = AppointmentRepository()

    var name by mutableStateOf("")
    var age by mutableStateOf("")
    var phone by mutableStateOf("")
    var selectedDoctor by mutableStateOf("")
    var selectedTimeSlot by mutableStateOf("")

    var selectedDoctorUid by mutableStateOf("")
    private val _appointments = mutableStateListOf<AppointmentData>()
    val appointments: List<AppointmentData> get() = _appointments

    private val _globalAppointments = mutableStateListOf<AppointmentData>()
    val globalAppointments: List<AppointmentData> get() = _globalAppointments


    fun isFormValid(): Boolean {
        return phone.length == 10 &&
                name.length > 3 &&
                selectedDoctor.isNotEmpty() &&
                age.isNotEmpty() &&
                selectedTimeSlot.isNotEmpty()&&
                !isSlotLocked(selectedTimeSlot)
    }


    val doctors = listOf(
        Pair("Dr. Sharma - Cardiologist", "sharma@hospital.com"),
        Pair("Dr. Patel - Dermatologist", "patel@hospital.com"),
        Pair("Dr. Khan - Pediatrician", "khan@hospital.com"),
        Pair("Dr. Mehta - Orthopedic Surgeon", "mehta@hospital.com")
    )
    val timeSlots = listOf(
        "9:00 AM",
        "10:00 AM",
        "11:00 AM",
        "2:00 PM",
        "3:00 PM",
        "4:00 PM"
    )
    fun onDoctorSelected(doctorName: String, doctorEmail: String) {
        selectedDoctor = doctorName
        selectedDoctorUid = doctorEmail
    }

    fun onConfirmAppointment(
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        repository.confirmAppointment(
            name = name,
            age = age,
            phone = phone,
            doctor = selectedDoctor,
            timeSlot = selectedTimeSlot,
            doctorId = selectedDoctorUid,
            onSuccess = { onSuccess() },
            onFailure = { error ->
                Log.e("Appointment", "Failed", error)
            }
        )
    }
    fun fetchAppointments() {
        repository.fetchAppointments(
            onDataChange = { list ->
                _appointments.clear()
                _appointments.addAll(list)
                list.forEach {
                    Log.d("TAG", "onDataChange: $it")
                }
            },
            onError = { error ->
                Log.e("Appointments", "Error fetching appointments", error.toException())
            }
        )
    }
    fun isSlotLocked(slot: String): Boolean {
        if (selectedDoctorUid.isEmpty()) return false
        val bookingCount = globalAppointments.count {
            it.doctorId == selectedDoctorUid && it.timeSlot == slot
        }
        return bookingCount >= 3
    }
    fun fetchAllAppointmentsGlobal(){
        repository.fetchAllAppointmentsGlobal(
            onDataChange = { list ->
                _globalAppointments.addAll(list) },
            onError = { error ->
                Log.e("Appointments", "Error fetching appointments", error.toException())
            }
        )}
    }
