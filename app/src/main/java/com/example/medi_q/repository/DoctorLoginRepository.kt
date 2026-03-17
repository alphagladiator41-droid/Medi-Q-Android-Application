package com.example.medi_q.repository

import com.google.firebase.auth.FirebaseAuth

class DoctorLoginRepository {

    private val auth = FirebaseAuth.getInstance()

    fun loginDoctor(
        email: String,
        password: String,
        onSuccess: () -> Unit,
        onError: (String?) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {
                    onSuccess()
                } else {
                    onError(task.exception?.message)
                }
            }
    }
}