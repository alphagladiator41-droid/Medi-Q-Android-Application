package com.example.medi_q.repository

import android.content.Context
import android.widget.Toast
import com.example.medi_q.data.model.Patient
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase

class PatientLoginRepo {

    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
    private val database: FirebaseDatabase = FirebaseDatabase.getInstance()

    fun loginPatient(
        context: Context,
        email: String,
        password: String,
        onSuccess: (Patient) -> Unit,
        onError: (String?) -> Unit
    ) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {
                    val uid = auth.currentUser?.uid
                    if (uid != null) {
                        database.getReference("patients")
                            .child(uid)
                            .get()
                            .addOnSuccessListener { snapshot ->
                                val patient = snapshot.getValue(Patient::class.java)
                                if (patient != null) {
                                    onSuccess(patient)
                                } else {
                                    Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
                                    onError("Patient data not found")
                                }
                            }
                            .addOnFailureListener {
                                Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
                                onError(it.message)
                            }
                    } else {
                        Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
                        onError("User ID not found")
                    }
                } else {
                    Toast.makeText(context, "Login Failed", Toast.LENGTH_SHORT).show()
                    onError(task.exception?.message)
                }
            }
    }
}