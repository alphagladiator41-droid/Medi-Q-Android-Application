package com.example.medi_q.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.medi_q.repository.DoctorLoginRepository

class DoctorLoginViewModel : ViewModel() {

    private val repository = DoctorLoginRepository()

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var isLoading by mutableStateOf(false)
        private set

    var loginError by mutableStateOf<String?>(null)
        private set


    fun onEmailChanged(newValue: String) {
        email = newValue
        loginError = null
    }

    fun onPasswordChanged(newValue: String) {
        password = newValue
        loginError = null
    }


    fun onLoginClick(onSuccess: () -> Unit) {

        if (email.isBlank() || password.isBlank()) {
            loginError = "Fields are empty"
            return
        }

        isLoading = true
        loginError = null

        repository.loginDoctor(
            email,
            password,

            onSuccess = {
                Log.d("TAG", "onLoginClick: success")
                isLoading = false
                onSuccess()
            },

            onError = { error ->
                loginError = error
                isLoading = false
                Log.d("TAG", "onLoginClick: Failure")
            }
        )
    }
}