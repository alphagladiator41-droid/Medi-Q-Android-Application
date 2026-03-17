
package com.example.medi_q.userInterface.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.PeopleOutline
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.medi_q.data.model.DashboardState
import com.example.medi_q.userInterface.component.BottomMenu
import com.example.medi_q.viewmodel.DoctorDashboardViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DoctorDashboardScreen(
    navController: NavController,
    viewModel: DoctorDashboardViewModel = viewModel()
) {

    LaunchedEffect(Unit) {
        viewModel.fetchDoctorAppointments()
    }

    val doctorThemeColor = Color(0xFFF39C12)

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Welcome Dr ${viewModel.doctorName}",
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = doctorThemeColor
                )
            )
        },

        bottomBar = {
            BottomMenu(navController, currentRoute)
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .background(Color(0xFFF8F9FA))
        ) {

            Text(
                text = "Appointments for today are ${viewModel.patientList.size}",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(16.dp),
                color = Color.Black
            )

            if (viewModel.patientList.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(
                            Icons.Default.PeopleOutline,
                            contentDescription = null,
                            modifier = Modifier.size(60.dp),
                            tint = Color.LightGray
                        )
                        Text("No patients scheduled", color = Color.Gray)
                    }
                }

            } else {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(viewModel.patientList) { appointment ->
                        PatientItemCard(appointment, doctorThemeColor)
                    }
                }
            }
        }
    }
}

@Composable
fun PatientItemCard(appointment: DashboardState, themeColor: Color) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Patient Avatar (Initials)
            Surface(
                modifier = Modifier.size(50.dp),
                shape = CircleShape,
                color = themeColor.copy(alpha = 0.2f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(
                        text = appointment.patientName.take(1).uppercase(),
                        fontWeight = FontWeight.Bold,
                        color = themeColor,
                        fontSize = 18.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(appointment.patientName, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Age: ${appointment.patientAge}", fontSize = 14.sp, color = Color.Gray)
                Text("Phone: ${appointment.phone}", fontSize = 14.sp, color = Color.Gray)
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(appointment.timeSlot, fontWeight = FontWeight.SemiBold, color = themeColor)

            }
        }
    }
}

