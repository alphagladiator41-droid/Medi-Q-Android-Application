package com.example.medi_q.userInterface.screens.patient_login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AssignmentTurnedIn
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.medi_q.navigation.Routes
import com.example.medi_q.userInterface.component.BottomMenu
import com.example.medi_q.viewmodel.PatientDashboardViewModel

class PatientDashboard {}

    @Composable
    fun PatientDashboardScreen(navController: NavController,
        viewModel: PatientDashboardViewModel = viewModel()
    ) {
        val currentRoute=navController.currentBackStackEntry?.destination?.route
        Scaffold(
            bottomBar = { BottomMenu(navController, currentRoute) }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFE3F2FD))
                    .padding(innerPadding),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp)
                ) {




        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE3F2FD)), // Soft background tint
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
            ) {
                // App Logo and Brand
                Surface(
                    modifier = Modifier.size(75.dp),
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFF00BCD4) // Cyan theme
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(16.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Medi-Q",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )
                Text(
                    text = "Smart Appointment System",
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(32.dp))

                // Welcome Message
                Text(
                    text = "Welcome !",
                    fontSize = 25.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Black
                )
                Text(
                    text = "Select an option below",
                    fontSize = 13.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(48.dp))

                DashboardActionCard(
                    title = "Book Appointment",
                    subtitle = "Schedule a new doctor visit",
                    icon = Icons.Default.EditCalendar,
                    iconBoxColor = Color(0xFF00BCD4),
                    onClick = { viewModel.onBookAppointmentClick()
                    navController.navigate(Routes.PatientBookAppointment)}
                )

                Spacer(modifier = Modifier.height(16.dp))

                DashboardActionCard(
                    title = "My Appointments",
                    subtitle = "View your scheduled visits",
                    icon = Icons.Default.AssignmentTurnedIn,
                    iconBoxColor = Color(0xFFFF9800),
                    onClick = { viewModel.onMyAppointmentsClick()
                        navController.navigate(Routes.PatientAllAppointments)
                    }
                )



                Spacer(modifier = Modifier.weight(1f))

                Text(
                    text = "Healthcare made simple and efficient",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    modifier = Modifier.padding(bottom = 24.dp)
                )
            }
        }
    }
            }
        }
    }

    @Composable
    fun DashboardActionCard(
        title: String,
        subtitle: String,
        icon: ImageVector,
        iconBoxColor: Color,
        onClick: () -> Unit
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(100.dp)
                .clickable { onClick() },
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    modifier = Modifier.size(50.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = iconBoxColor
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(10.dp)
                    )
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column {
                    Text(
                        text = title,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                    Text(
                        text = subtitle,
                        fontSize = 14.sp,
                        color = Color.Gray
                    )
                }
            }
        }
    }






@Preview(showBackground = true, showSystemUi = true)
@Composable
fun DashboardPreview() {
//    PatientDashboard().PatientDashboardScreen()

}