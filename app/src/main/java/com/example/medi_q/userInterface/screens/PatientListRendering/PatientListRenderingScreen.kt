package com.example.medi_q.userInterface.screens.PatientListRendering


import com.example.medi_q.viewmodel.AppointmentViewModel
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.medi_q.data.model.AppointmentData
import com.example.medi_q.data.model.ListRenderingPatientData
import com.example.medi_q.navigation.Routes
import com.example.medi_q.userInterface.screens.patient_login.BookAppointment


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PatientAppointmentsScreen(navController: NavController,
                              viewModel: AppointmentViewModel = viewModel()

) {
    LaunchedEffect(Unit) {
        viewModel.fetchAppointments()
    }

    val patientThemeColor = Color(0xFF00BCD4) // Cyan theme from Patient Dashboard
    val pinkGradient = Brush.verticalGradient(listOf(Color(0xFFEC407A), Color(0xFFD81B60)))
    val lightPinkBg = Color(0xFFFFF1F4)

    Scaffold(
        topBar = {
            Box {
                Box(
                    Modifier.fillMaxWidth().height(70.dp).background(pinkGradient)
                )

                TopAppBar(
                    title = { Text("Patient Dashboard", fontWeight = FontWeight.Bold) },
                    navigationIcon = {
                        IconButton(onClick = {
                            navController.navigate(Routes.PatientDashboardScreen)
                        }) {
                            Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        titleContentColor = Color.White,
                        navigationIconContentColor = Color.White

                    )
                )
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(lightPinkBg) 
        ) {
            // Section Header
            Text(
                text = "Your Appointments",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(16.dp),
                color = Color.DarkGray
            )


            if (viewModel.appointments.isEmpty()) {

                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.EventAvailable,
                            contentDescription = null,
                            modifier = Modifier.size(64.dp),
                            tint = Color.LightGray
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("No appointments found", color = Color.Gray)
                    }
                }
            } else {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(viewModel.appointments) { appointment ->
                        AppointmentCard(appointment, patientThemeColor)
                    }
                }
            }
        }
    }
}

@Composable
fun AppointmentCard(appointment: AppointmentData, themeColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFFFD1DC)
        ),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ){
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = appointment.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = appointment.doctor,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Text(
                    text = appointment.age,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = appointment.timeSlot,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = themeColor
                )
            }
        }
    }
}



