package com.example.medi_q.userInterface.screens.patient_login

import android.Manifest
import android.os.Build
import android.os.Trace.isEnabled
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import com.example.medi_q.viewmodel.AppointmentViewModel
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.medi_q.navigation.Routes
import com.example.medi_q.util.NotificationHelper



class BookAppointment {}

@Composable
fun AppointmentScreen(navController: NavController, viewModel: AppointmentViewModel = viewModel()) {
    val context = LocalContext.current
    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            if (!isGranted) {
                Toast.makeText(context, "Permission denied. You won't see notifications.", Toast.LENGTH_SHORT).show()
            }
        }
    )
    LaunchedEffect(Unit) {
        viewModel.fetchAllAppointmentsGlobal()
        viewModel.fetchAppointments()
    }
    LaunchedEffect(Unit) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }
    val notificationHelper = remember { NotificationHelper(context) }
    val pinkGradient = Brush.verticalGradient(listOf(Color(0xFFEC407A), Color(0xFFD81B60)))
    val lightPinkBg = Color(0xFFFFF1F4)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(lightPinkBg)
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.2f)
                .background(pinkGradient, RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .padding(20.dp)
        ) {
            Column(modifier = Modifier.align(Alignment.BottomStart)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
                    Text(" Back to Dashboard", color = Color.White, fontSize = 14.sp,
                        modifier = Modifier.clickable {
                            navController.navigate(Routes.PatientDashboardScreen)
                        })
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text("Book Appointment", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Schedule your visit with a doctor", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
            }
        }

        // Form
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            Row(modifier = Modifier.fillMaxWidth(), Arrangement.spacedBy(8.dp)) {
                SmallInput(value = viewModel.name, onValueChange = { viewModel.name = it }, label = "Name", icon = Icons.Default.Person, modifier = Modifier.weight(1.5f))
                SmallInput(value = viewModel.age, onValueChange = { viewModel.age = it }, label = "Age", icon = Icons.Default.Badge, modifier = Modifier.weight(0.7f))
            }

            SmallInput(value = viewModel.phone, onValueChange = { viewModel.phone = it }, label = "Phone", icon = Icons.Default.Phone)


            DoctorDropdown(viewModel)


            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Schedule, contentDescription = null, tint = Color(0xFFD81B60), modifier = Modifier.size(16.dp))
                    Text(" Select Time", fontSize = 14.sp, fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(start = 4.dp))
                }
                Spacer(modifier = Modifier.height(8.dp))

                val chunks = viewModel.timeSlots.chunked(3)
                chunks.forEach { rowSlots ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        rowSlots.forEach { slot ->
                            val isLocked = viewModel.isSlotLocked(slot) // Check lock status

                            TimeSlotChip(
                                slot = slot,
                                isSelected = viewModel.selectedTimeSlot == slot,
                                onSelect = {
                                    if (!isLocked) { viewModel.selectedTimeSlot = slot }
                                },
                                isLocked = isLocked,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }

            }

            val isEnabled=viewModel.isFormValid()
            val context = LocalContext.current
            Button(
                onClick = {viewModel.onConfirmAppointment(
                    onSuccess = {
                        notificationHelper.sendAppointmentNotification(
                            doctorName = viewModel.selectedDoctor,
                            timeSlot = viewModel.selectedTimeSlot
                        )
                        Toast.makeText(context, "Appointment booked successfully!", Toast.LENGTH_SHORT).show()
                        navController.navigate(Routes.PatientDashboardScreen)
                    },
                    onFailure = { error ->
                        Toast.makeText(context, "Failed: ${error.message}", Toast.LENGTH_SHORT).show()
                    }
                )
                    viewModel.fetchAppointments()},
                enabled = isEnabled,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFD1DC),
                    disabledContainerColor = Color(0xFFE0E0E0),
                    contentColor = Color.White,
                    disabledContentColor = Color.DarkGray
                ),
                contentPadding = PaddingValues()

            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(  if (isEnabled) pinkGradient else Brush.linearGradient(
                            colors = listOf(Color(0xFFE0E0E0), Color(0xFFE0E0E0)) // grey when disabled
                        )),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Confirm Appointment", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    }
}

@Composable
fun DoctorDropdown(viewModel: AppointmentViewModel) {
    var expanded by remember { mutableStateOf(false) }
    Column {
        Text("Select Doctor", fontSize = 12.sp, color = Color.DarkGray, fontWeight = FontWeight.Medium)
        Box {
            OutlinedTextField(
                value = viewModel.selectedDoctor,
                onValueChange = {},
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                placeholder = { Text("Choose a doctor", fontSize = 12.sp) },
                leadingIcon = { Icon(Icons.Default.MedicalServices, contentDescription = null, tint = Color(0xFFD81B60)) },
                trailingIcon = {
                    Icon(
                        imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = null,
                        modifier = Modifier.clickable { expanded = !expanded }
                    )
                },
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFEC407A),
                    unfocusedBorderColor = Color.LightGray,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )
            DropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {

                viewModel.doctors.forEach { (doctorName, doctorEmail) ->
                    DropdownMenuItem(
                        text = { Text(doctorName) },
                        onClick = {
                            viewModel.onDoctorSelected(doctorName, doctorEmail)
                            expanded = false
                        }
                    )
                }

            }
        }
    }
}


@Composable
    fun SmallInput(
        value: String,
        onValueChange: (String) -> Unit,
        label: String,
        icon: ImageVector,
        placeholder: String = "",
        modifier: Modifier = Modifier
    ) {
        Column(modifier = modifier) {
            Text(label, fontSize = 12.sp, color = Color.DarkGray, fontWeight = FontWeight.Medium)
            OutlinedTextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text(placeholder, fontSize = 12.sp) },
                leadingIcon = { Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp), tint = Color(0xFFD81B60)) },
                shape = RoundedCornerShape(12.dp),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFFEC407A),
                    unfocusedBorderColor = Color.LightGray,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,

                )
            )
        }
    }

@Composable
fun TimeSlotChip(
    slot: String,
    isSelected: Boolean,
    onSelect: () -> Unit,
    isLocked: Boolean,
    modifier: Modifier
) {
    Surface(
        modifier = modifier
            .height(45.dp)
            .clickable(enabled = !isLocked) { onSelect() },
        shape = RoundedCornerShape(12.dp),
        color = when {
            isLocked -> Color.LightGray
            isSelected -> Color(0xFFEC407A)
            else -> Color.White
        },
        border = if (isSelected || isLocked) null else BorderStroke(1.dp, Color.LightGray)
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = if (isLocked) "Locked" else slot,
                fontSize = 12.sp,
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                color = if (isLocked) Color.DarkGray else if (isSelected) Color.White else Color.Black
            )
        }
    }
}




@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AppointmentScreenPreview() {

    AppointmentScreen(rememberNavController(),viewModel())
}