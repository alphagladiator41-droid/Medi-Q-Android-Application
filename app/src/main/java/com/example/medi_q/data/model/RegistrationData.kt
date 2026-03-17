package com.example.medi_q.data.model

sealed class PatientRegistrationEvents {
    data class NameChanged(val value: String) : PatientRegistrationEvents()
    data class EmailChanged(val value: String) : PatientRegistrationEvents()
    data class AgeChanged(val value: String) : PatientRegistrationEvents()
    data class PasswordChanged(val value: String) : PatientRegistrationEvents()
    data class TermsChanged(val value: Boolean) : PatientRegistrationEvents()
    object RegisterClicked : PatientRegistrationEvents()
}

data class PatientRegistrationState(
    val name: String = "",
    val email: String = "",
    val age: String = "",
    val password: String = "",
    val isTermsChecked: Boolean = false,
    val isRegistrationSuccess:Boolean=false
)