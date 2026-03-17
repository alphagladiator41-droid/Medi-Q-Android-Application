package com.example.medi_q.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class PatientRepository {

    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()
    private val patientsRef = database.getReference("patients")

    fun registerPatient(
        name: String,
        email: String,
        age: String,
        password: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val uid = auth.currentUser?.uid ?: return@addOnCompleteListener
                    val patientData = mapOf(
                        "name" to name,
                        "email" to email,
                        "age" to age,
                    )
                    patientsRef.child(uid).setValue(patientData)
                        .addOnSuccessListener { onSuccess() }
                        .addOnFailureListener { onFailure(it) }
                } else {
                    task.exception?.let { onFailure(it) }
                }
            }
    }
}
