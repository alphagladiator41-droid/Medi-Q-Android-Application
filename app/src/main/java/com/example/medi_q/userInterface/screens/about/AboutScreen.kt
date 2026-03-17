package com.example.medi_q.userInterface.screens.about

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.medi_q.R
import com.example.medi_q.navigation.Routes
import com.example.medi_q.userInterface.component.BottomMenu

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AboutScreenFunction(
    navController: NavController
) {

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(

        topBar = {
            TopAppBar(
                title = { Text("About Medi-Q") },
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },

        bottomBar = {
            BottomMenu(navController, currentRoute)
        }

    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF1F7F9))
                .padding(padding)
                .padding(16.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            item { Spacer(modifier = Modifier.height(20.dp)) }

            item {
                Surface(
                    modifier = Modifier.size(70.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color(0xFF00BCD4)
                ) {
                    Icon(
                        imageVector = Icons.Default.Favorite,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }

            item {
                Text(
                    "About Medi-Q",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                Text(
                    "Your Trusted Healthcare Partner",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text("Our Mission", fontWeight = FontWeight.Bold, fontSize = 18.sp)

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "At Medi-Q, we're revolutionizing healthcare by making appointment booking simple, efficient, and accessible. Our mission is to connect patients with quality healthcare providers seamlessly.",
                            fontSize = 14.sp,
                            lineHeight = 20.sp,
                            color = Color.DarkGray
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }

            item {
                Row(modifier = Modifier.fillMaxWidth()) {

                    StatCard(
                        Modifier.weight(1f),
                        "10,000+",
                        "Active Users",
                        R.drawable.group_icon,
                        Color(0xFFE0F7FA),
                        Color(0xFF00BCD4)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    StatCard(
                        Modifier.weight(1f),
                        "500+",
                        "Doctors",
                        R.drawable.outline_account_circle_24,
                        Color(0xFFFFF3E0),
                        Color(0xFFFF9800)
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }

            item {
                Row(modifier = Modifier.fillMaxWidth()) {

                    StatCard(
                        Modifier.weight(1f),
                        "24/7",
                        "Available",
                        R.drawable.timer,
                        Color(0xFFE8F5E9),
                        Color(0xFF4CAF50)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    StatCard(
                        Modifier.weight(1f),
                        "Secure",
                        "Protected Data",
                        R.drawable.outline_shield_24,
                        Color(0xFFF3E5F5),
                        Color(0xFF9C27B0)
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(24.dp)) }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {

                    Column(modifier = Modifier.padding(20.dp)) {

                        Text("Core Values", fontWeight = FontWeight.Bold, fontSize = 18.sp)

                        Spacer(modifier = Modifier.height(16.dp))

                        ValueItem(
                            "Patient-Centered Care",
                            "We put patients first, ensuring their comfort.",
                            Icons.Default.Info,
                            Color(0xFF00BCD4)
                        )

                        ValueItem(
                            "Compassion",
                            "We care deeply about every individual's health.",
                            Icons.Default.Favorite,
                            Color(0xFFFFC107)
                        )

                        ValueItem(
                            "Trust & Security",
                            "Your privacy and data security are our priorities.",
                            Icons.Default.Info,
                            Color(0xFF4CAF50)
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }

            item {
                Text(
                    "Making healthcare accessible, one appointment at a time",
                    fontSize = 12.sp,
                    color = Color.Gray,
                    textAlign = TextAlign.Center
                )
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
fun StatCard(
    modifier: Modifier,
    value: String,
    label: String,
    icon: Int,
    bgColor: Color,
    iconColor: Color
) {

    Card(
        modifier = modifier.height(120.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Surface(
                shape = CircleShape,
                color = bgColor,
                modifier = Modifier.size(40.dp)
            ) {
                Icon(
                    painter = painterResource(icon),
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.padding(8.dp)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(value, fontWeight = FontWeight.Bold, fontSize = 16.sp)

            Text(label, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ValueItem(
    title: String,
    desc: String,
    icon: ImageVector,
    color: Color
) {

    Row(modifier = Modifier.padding(vertical = 8.dp)) {

        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))

        Spacer(modifier = Modifier.width(12.dp))

        Column {

            Text(title, fontWeight = FontWeight.SemiBold, fontSize = 15.sp)

            Text(desc, fontSize = 13.sp, color = Color.Gray)
        }
    }
}