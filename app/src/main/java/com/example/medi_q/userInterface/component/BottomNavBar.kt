package com.example.medi_q.userInterface.component

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.medi_q.navigation.Routes
import com.example.medi_q.ui.theme.MediQTheme
import com.google.firebase.auth.FirebaseAuth


class BottomNavBar : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MediQTheme {

            }
        }
    }
}


@Composable
fun BottomMenu(
    navController: NavController,
    currentRoute: String?
) {
    var showLogoutDialog by remember { mutableStateOf(false) }
    var showLoginPrompt by remember { mutableStateOf(false) }
    val context = LocalContext.current

    if (showLogoutDialog) {
        AlertDialog(
            onDismissRequest = { showLogoutDialog = false },
            title = { Text(text = "Logout") },
            text = { Text(text = "Are you sure you want to logout from the application?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        showLogoutDialog = false
                        FirebaseAuth.getInstance().signOut()
                        navController.navigate(Routes.UserHome) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                ) {
                    Text("Yes")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showLogoutDialog = false }
                ) {
                    Text("No")
                }
            }
        )
    }

    if (showLoginPrompt) {
        AlertDialog(
            onDismissRequest = { showLoginPrompt = false },
            title = { Text(text = "Authentication Required") },
            text = { Text(text = "Please Login Into MEDI-Q to access this feature.") },
            confirmButton = {
                TextButton(
                    onClick = { showLoginPrompt = false }
                ) {
                    Text("OK")
                }
            }
        )
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp),
        shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        shadowElevation = 10.dp,
        color = Color.White
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceAround
        ) {

            BottomItem(
                icon = Icons.Default.Home,
                label = "Home",
                selected = currentRoute == Routes.UserHome
            ) {
                navController.navigate(Routes.UserHome) {
                    popUpTo(Routes.UserHome)
                    launchSingleTop = true
                }
            }

            BottomItem(
                icon = Icons.Default.Warning,
                label = "SOS",
                selected = currentRoute == Routes.SOS
            ) {
                navController.navigate(Routes.SOS) {
                    launchSingleTop = true
                }
            }

            BottomItem(
                icon = Icons.Default.BarChart,
                label = "About",
                selected = currentRoute == Routes.About
            ) {
                navController.navigate(Routes.About) {
                    launchSingleTop = true
                }
            }

            BottomItem(
                icon = Icons.Default.Person,
                label = "Contact",
                selected = currentRoute == Routes.Contact
            ) {
                navController.navigate(Routes.Contact) {
                    launchSingleTop = true
                }
            }

            BottomItem(
                icon = Icons.Default.ExitToApp,
                label = "Logout",
                selected = false
            ) {
                if (currentRoute == Routes.UserHome) {
                    showLoginPrompt = true
                } else {
                    showLogoutDialog = true
                }
            }
        }
    }
}

@Composable
fun BottomItem(
    icon: ImageVector,
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable { onClick() }
            .padding(horizontal = 12.dp)
    ) {

        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = if (selected) Color(0xFF1976D2) else Color.Gray,
            modifier = Modifier.size(26.dp)
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = label,
            fontSize = 12.sp,
            fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
            color = if (selected) Color(0xFF1976D2) else Color.Gray
        )
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    MediQTheme {
//        Greeting2("Android")
//        BottomMenu()
    }
}
