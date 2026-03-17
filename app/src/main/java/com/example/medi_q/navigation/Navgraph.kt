package com.example.medi_q.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.medi_q.data.model.DoctorList
import com.example.medi_q.userInterface.screens.PatientListRendering.PatientAppointmentsScreen
import com.example.medi_q.userInterface.screens.about.AboutScreenFunction
import com.example.medi_q.userInterface.screens.contact.ContactScreen
import com.example.medi_q.userInterface.screens.dashboard.DoctorDashboardScreen
import com.example.medi_q.userInterface.screens.doctor_login.DoctorLogin
import com.example.medi_q.userInterface.screens.emergency_sos.EmergencySOSScreen
import com.example.medi_q.userInterface.screens.home.RoleSelectionPage
import com.example.medi_q.userInterface.screens.patient_login.AppointmentScreen
import com.example.medi_q.userInterface.screens.patient_login.PatientDashboardScreen
import com.example.medi_q.userInterface.screens.patient_login.PatientLogin
import com.example.medi_q.userInterface.screens.patient_registration.PatientRegistrationScreen
import com.example.medi_q.userInterface.screens.splashscreen.MediQScreen
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import kotlinx.coroutines.delay


@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val auth = FirebaseAuth.getInstance()
    val database = FirebaseDatabase.getInstance()

    NavHost(navController = navController, startDestination = Routes.Splash) {
        composable(Routes.Splash) {
            MediQScreen()
            LaunchedEffect(Unit) {
                delay(1000)
                val currentUser = auth.currentUser

                if (currentUser != null) {
                    val userEmail = currentUser.email ?: ""


                    if (DoctorList.emails.contains(userEmail)) {
                        navController.navigate(Routes.DoctorDashboard) {
                            popUpTo(Routes.Splash) { inclusive = true }
                        }
                    } else {
                        database.getReference("patients").child(currentUser.uid).get()
                            .addOnSuccessListener { snapshot ->
                                if (snapshot.exists()) {
                                    navController.navigate(Routes.PatientDashboardScreen) {
                                        popUpTo(Routes.Splash) { inclusive = true }
                                    }
                                } else {
                                    navController.navigate(Routes.UserHome) {
                                        popUpTo(Routes.Splash) { inclusive = true }
                                    }
                                }
                            }
                            .addOnFailureListener {
                                navController.navigate(Routes.UserHome) {
                                    popUpTo(Routes.Splash) { inclusive = true }
                                }
                            }
                    }
                } else {
                    navController.navigate(Routes.UserHome) {
                        popUpTo(Routes.Splash) { inclusive = true }
                    }
                }
            }
        }



    composable(Routes.UserHome) {
            RoleSelectionPage(navController)
        }

        composable(Routes.PatientLogin) {
            PatientLogin(navController)
        }

        composable(Routes.DoctorLogin) {
            DoctorLogin(navController)
        }
        composable(Routes.PatientDashboardScreen) {
            PatientDashboardScreen(navController)
        }
        composable(Routes.PatientBookAppointment) {
            AppointmentScreen(navController)
        }
        composable(Routes.PatientAllAppointments) {
            PatientAppointmentsScreen(navController)
        }

        composable(Routes.DoctorDashboard) {
            DoctorDashboardScreen(navController)
        }

        composable(Routes.PatientRegistration) {
            PatientRegistrationScreen(
                navController = navController,
                onBackClick = { navController.popBackStack() },
                onLoginClick = { navController.navigate(Routes.PatientLogin) }
            )
        }

        composable(Routes.SOS) {
            EmergencySOSScreen(navController)
        }
        composable(Routes.About) {
            AboutScreenFunction(navController)
        }
        composable(Routes.Contact) {
            ContactScreen(navController)
        }
    }
}
