

package com.example.medi_q.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.medi_q.data.model.PatientRegistrationEvents
import com.example.medi_q.data.model.PatientRegistrationState
import com.example.medi_q.repository.PatientRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class PatientRegistrationViewModel : ViewModel() {

    private val repository = PatientRepository()

    private val _state = MutableStateFlow(PatientRegistrationState())
    val state: StateFlow<PatientRegistrationState> = _state

    fun onEvent(event: PatientRegistrationEvents) {
        when (event) {
            is PatientRegistrationEvents.NameChanged -> _state.value = _state.value.copy(name = event.value)
            is PatientRegistrationEvents.EmailChanged -> _state.value = _state.value.copy(email = event.value)
            is PatientRegistrationEvents.AgeChanged -> _state.value = _state.value.copy(age = event.value)
            is PatientRegistrationEvents.PasswordChanged-> _state.value = _state.value.copy(password = event.value)
            is PatientRegistrationEvents.TermsChanged -> _state.value = _state.value.copy(isTermsChecked = event.value)
            PatientRegistrationEvents.RegisterClicked -> registerPatient()
        }
    }

    fun isFormValid(): Boolean {
        val currentState = _state.value
        return currentState.name.isNotBlank() &&
                currentState.email.isNotBlank() &&
                currentState.age.isNotBlank() &&
                currentState.password.length >= 6 &&
                currentState.isTermsChecked
    }

    private fun registerPatient() {
        val currentState = _state.value
        viewModelScope.launch {
            repository.registerPatient(
                name = currentState.name,
                email = currentState.email,
                age = currentState.age,
                password = currentState.password,
                onSuccess = {
                    _state.value = _state.value.copy(isRegistrationSuccess = true)
                },
                onFailure = {
                    _state.value = _state.value.copy(isRegistrationSuccess = false)
                }
            )
        }
    }
}
