package com.example.medi_q.userInterface.screens.emergency_sos

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.medi_q.data.model.EmergencyContact
import com.example.medi_q.data.model.EmergencySOSEvent
import com.example.medi_q.userInterface.component.BottomMenu
import com.example.medi_q.viewmodel.EmergencySOSViewModel


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EmergencySOSScreen(
    navController: NavController,
    viewModel: EmergencySOSViewModel = viewModel()
) {

    val context = LocalContext.current
    val state = viewModel.state

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("Emergency SOS") },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },

        bottomBar = {
            BottomMenu(navController, currentRoute)
        }

    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFFFFF8EC),
                            Color(0xFFFFFFFF)
                        )
                    )
                )
                .padding(padding)
                .padding(24.dp)
        ) {

            SOSHeader()

            Spacer(modifier = Modifier.height(20.dp))

            EmergencyCallCard {
                openDialer(context, "108")
                viewModel.onEvent(
                    EmergencySOSEvent.OnCallClick("108")
                )
                openDialer(context, "108")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Emergency Contacts",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(12.dp))

            state.contacts.forEach { contact ->
                EmergencyContactCard(contact) {
                    viewModel.onEvent(
                        EmergencySOSEvent.OnCallClick(contact.phone)
                    )
                    openDialer(context, contact.phone)
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
@Composable
fun SOSHeader() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Card(
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Icon(
                Icons.Default.Warning,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier
                    .size(60.dp)
                    .background(Color(0xFFE65100), RoundedCornerShape(16.dp))
                    .padding(14.dp)
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "Emergency SOS",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFD32F2F)
        )
        Text(
            text = "Quick access to emergency services",
            color = Color.Gray,
            fontSize = 14.sp
        )
    }
}

@Composable
fun EmergencyCallCard(onCallClick: () -> Unit) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFD32F2F)
        ),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Need Immediate Help?",
                color = Color.White,
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Tap below to call emergency services",
                color = Color.White.copy(alpha = 0.8f),
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Card(
                colors = CardDefaults.cardColors(Color.White),
                elevation = CardDefaults.cardElevation(8.dp)
            ){
                Button(
                    onClick = onCallClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color.White
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        Icons.Default.Call,
                        contentDescription = null,
                        tint = Color.Red
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "CALL 108 NOW",
                        color = Color.Red
                    )
                }
            }
        }
    }
}

@Composable
fun EmergencyContactCard(
    contact: EmergencyContact,
    onCallClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCallClick() },
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                contact.icon,
                contentDescription = null,
                tint = Color.Red
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(contact.title, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.padding(4.dp))
                Text(
                    contact.phone,
                    color = Color.Gray,
                    fontSize = 13.sp
                )
            }
            Card(

                colors = CardDefaults.cardColors(Color(0xFFD32F2F)),
                elevation = CardDefaults.cardElevation(8.dp)
            ) {
                Icon(
                    Icons.Default.Call,
                    contentDescription = null,
                    tint = Color.White
                )
            }
        }
    }
}

fun openDialer(context: android.content.Context, phone: String) {
    val intent = Intent(Intent.ACTION_DIAL)
    intent.data = Uri.parse("tel:$phone")
    context.startActivity(intent)
}

@Preview(showBackground = true)
@Composable
fun PatientRegistrationPreview() {
//    EmergencySOSScreen()
}
