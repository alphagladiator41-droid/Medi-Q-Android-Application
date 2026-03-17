package com.example.medi_q.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.medi_q.data.model.Patient
import com.example.medi_q.repository.PatientLoginRepo

class PatientViewModel : ViewModel() {

    private val repository = PatientLoginRepo()

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    var loginError by mutableStateOf<String?>(null)
        private set

    var patientProfile by mutableStateOf<Patient?>(null)
        private set


    fun onEmailChanged(newValue: String) {
        email = newValue
    }

    fun onPasswordChanged(newValue: String) {
        password = newValue
    }

    fun onLoginClick(
        context: Context,
        onSuccess: (Patient) -> Unit
    ) {

        if (email.isBlank() || password.isBlank()) {
            loginError = "Email and password cannot be empty"
            return
        }

        isLoading = true
        loginError = null

        repository.loginPatient(
            context,
            email,
            password,
            onSuccess = { patient ->
                patientProfile = patient
                isLoading = false
                onSuccess(patient)
            },
            onError = { error ->
                loginError = error
                isLoading = false
            }
        )
    }
}