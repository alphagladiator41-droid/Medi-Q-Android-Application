package com.example.medi_q.userInterface.screens.patient_registration

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
import com.example.medi_q.data.model.PatientRegistrationEvents
import com.example.medi_q.data.model.PatientRegistrationState
import com.example.medi_q.userInterface.component.BottomMenu
import com.example.medi_q.viewmodel.PatientRegistrationViewModel

@Composable
fun PatientRegistrationScreen(
    navController: NavController,
    viewModel: PatientRegistrationViewModel = viewModel(),
    onBackClick: () -> Unit = {},
    onLoginClick: () -> Unit = {}
) {

    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    LaunchedEffect(state.isRegistrationSuccess) {
        if (state.isRegistrationSuccess) {
            Toast.makeText(
                context,
                "Registration Successful",
                Toast.LENGTH_SHORT
            ).show()

            onLoginClick()
        }
    }

    Scaffold(
        bottomBar = {
            BottomMenu(navController, currentRoute)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFE3F2FD))
                .padding(innerPadding)
                .padding(16.dp)
        ) {

            BackButton(onBackClick)

            Spacer(modifier = Modifier.height(20.dp))

            CardContainer {

                LogoSection()

                Spacer(modifier = Modifier.height(20.dp))

                RegistrationField(
                    value = state.name,
                    label = "Name",
                    placeholder = "Enter your name",
                    icon = Icons.Default.Person
                ) {
                    viewModel.onEvent(PatientRegistrationEvents.NameChanged(it))
                }

                RegistrationField(
                    value = state.email,
                    label = "Email",
                    placeholder = "Enter your email",
                    icon = Icons.Default.Email
                ) {
                    viewModel.onEvent(PatientRegistrationEvents.EmailChanged(it))
                }

                RegistrationField(
                    value = state.age,
                    label = "Age",
                    placeholder = "Enter your age",
                    icon = Icons.Default.DateRange
                ) {
                    viewModel.onEvent(PatientRegistrationEvents.AgeChanged(it))
                }

                RegistrationField(
                    value = state.password,
                    label = "Password",
                    placeholder = "Enter your Password",
                    icon = Icons.Default.Key
                ) {
                    viewModel.onEvent(PatientRegistrationEvents.PasswordChanged(it))
                }

                TermsCheckbox(
                    checked = state.isTermsChecked,
                    onCheckedChange = {
                        viewModel.onEvent(
                            PatientRegistrationEvents.TermsChanged(it)
                        )
                    }
                )

                Spacer(modifier = Modifier.height(16.dp))

                RegisterButton(
                    state = state,

                    onClick = {
                        viewModel.onEvent(
                            PatientRegistrationEvents.RegisterClicked
                        )
                    }
                )

                Spacer(modifier = Modifier.height(12.dp))

                LoginText(onLoginClick)
            }
        }
    }
}

@Composable
fun BackButton(onBackClick: () -> Unit) {
    TextButton(onClick = onBackClick) {
        Icon(Icons.Default.ArrowBack, contentDescription = null)
        Spacer(modifier = Modifier.width(4.dp))
        Text("Back")
    }
}

@Composable
fun LogoSection() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {

        Icon(
            Icons.Default.Favorite,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier
                .size(70.dp)
                .background(
                    Color(0xFF29B6F6),
                    RoundedCornerShape(16.dp)
                )
                .padding(16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            "Medi-Q",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "Patient Registration",
            fontSize = 14.sp
        )
    }
}

@Composable
fun CardContainer(content: @Composable ColumnScope.() -> Unit) {

    Card(
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(Color.White),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {

        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            content = content
        )
    }
}

@Composable
fun RegistrationField(
    value: String,
    label: String,
    placeholder: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onValueChange: (String) -> Unit
) {

    Column {

        Text(label, fontWeight = FontWeight.Bold)

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder) },
            leadingIcon = {
                Icon(icon, contentDescription = null)
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
fun TermsCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {

        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = Color(0xFF00BCD4),
                uncheckedColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.width(8.dp))

        Text("I agree to the Terms & Conditions")
    }
}

@Composable
fun RegisterButton(
    state: PatientRegistrationState,
    onClick: () -> Unit
) {

    val isEnabled =
        state.name.isNotBlank() &&
                state.email.isNotBlank() &&
                state.age.isNotBlank() &&
                state.password.length >= 6 &&
                state.isTermsChecked


    Button(
        onClick = onClick,
        enabled = isEnabled,
        modifier = Modifier
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent
        ),
        contentPadding = PaddingValues()
    ) {

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    if (isEnabled) {
                        Brush.horizontalGradient(
                            listOf(
                                Color(0xFF00BCD4),
                                Color(0xFF00838F)
                            )
                        )
                    } else {
                        Brush.horizontalGradient(
                            listOf(
                                Color(0xFFE0E0E0),
                                Color(0xFFE0E0E0)
                            )
                        )
                    },
                    RoundedCornerShape(10.dp)
                ),
            contentAlignment = Alignment.Center
        ) {

            Text("Register", color = Color.White)
        }
    }
}

@Composable
fun LoginText(onLoginClick: () -> Unit) {

    Row {

        Text("Already have an account? ")

        Text(
            "Login",
            modifier = Modifier.clickable { onLoginClick() },
            color = Color(0xFF00BCD4),
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PatientRegistrationPreview() {
//    PatientRegistrationScreen()
}