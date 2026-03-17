package com.example.medi_q.repository

import android.util.Log
import com.example.medi_q.data.model.AppointmentData
import com.example.medi_q.data.model.DashboardState
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class DoctorDashboardRepository {

    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()

    fun fetchDoctorAppointments(
        onDoctorName: (String) -> Unit,
        onDataChange: (List<DashboardState>) -> Unit,
        onError: (DatabaseError) -> Unit
    ) {

        val doctorEmail = auth.currentUser?.email ?: return
        val doctorName = doctorEmail.substringBefore("@")
        onDoctorName(doctorName)

        val appointmentsRef = database.getReference("patientAppointments")

        appointmentsRef.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                val list = mutableListOf<DashboardState>()

                for (patientNode in snapshot.children) {
                    for (data in patientNode.children) {

                        val appointment = data.getValue(AppointmentData::class.java)

                        if (appointment?.doctorId == doctorEmail) {

                            Log.d(
                                "DoctorAppointments",
                                "Patient: ${appointment.name}, Age: ${appointment.age}, Phone: ${appointment.phone}, Time: ${appointment.timeSlot}"
                            )

                            list.add(
                                DashboardState(
                                    patientName = appointment.name,
                                    patientAge = appointment.age,
                                    phone = appointment.phone,
                                    timeSlot = appointment.timeSlot
                                )
                            )
                        }
                    }
                }

                onDataChange(list)
            }

            override fun onCancelled(error: DatabaseError) {
                onError(error)
            }
        })
    }
}