package com.example.medi_q.repository

import com.example.medi_q.data.model.AppointmentData
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class AppointmentRepository {

    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance()
    fun confirmAppointment(
        name: String,
        age: String,
        phone: String,
        doctor: String,
        timeSlot: String,
        doctorId: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val uid = auth.currentUser?.uid ?: return
        val appointmentsRef = database.getReference("patientAppointments").child(uid)

        val newAppointmentRef = appointmentsRef.push()
        val appointmentId = newAppointmentRef.key ?: ""

        val appointmentData = AppointmentData(
            id = appointmentId,
            name = name,
            age = age,
            phone = phone,
            doctor = doctor,
            timeSlot = timeSlot,
            doctorId = doctorId
        )

        newAppointmentRef.setValue(appointmentData)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { onFailure(it) }
    }
    fun fetchAppointments(
        onDataChange: (List<AppointmentData>) -> Unit,
        onError: (DatabaseError) -> Unit
    ) {

        val uid = auth.currentUser?.uid ?: return
        val appointmentsRef = database.getReference("patientAppointments").child(uid)

        appointmentsRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val list = mutableListOf<AppointmentData>()
                for (data in snapshot.children) {
                    val appointment = data.getValue(AppointmentData::class.java)
                    appointment?.let { list.add(it) }
                }
                onDataChange(list)
            }
            override fun onCancelled(error: DatabaseError) {
                onError(error)
            }
        })
    }

    fun fetchAllAppointmentsGlobal(
        onDataChange: (List<AppointmentData>) -> Unit,
        onError: (DatabaseError) -> Unit
    ) {
        val globalRef = database.getReference("patientAppointments")

        globalRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val allAppointments = mutableListOf<AppointmentData>()

                for (userSnapshot in snapshot.children) {
                    for (appointmentSnapshot in userSnapshot.children) {
                        val appointment = appointmentSnapshot.getValue(AppointmentData::class.java)
                        appointment?.let { allAppointments.add(it) }
                    }
                }
                onDataChange(allAppointments)
            }

            override fun onCancelled(error: DatabaseError) {
                onError(error)
            }
        })
    }

}