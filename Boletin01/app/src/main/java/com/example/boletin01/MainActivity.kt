package com.example.boletin01

import android.icu.text.CaseMap
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.boletin01.ui.theme.Boletin01Theme
import com.example.boletin01.ui.theme.Pink40
import com.example.boletin01.views.ExperienceSlider
import com.example.boletin01.views.HeaderBanner
import com.example.boletin01.views.NotificationSettings
import com.example.boletin01.views.ProfileHeader
import com.example.boletin01.views.ProfileSummaryCard
import com.example.boletin01.views.RegisterForm
import com.example.boletin01.views.RoleSelector
import com.example.boletin01.views.TechInterests
import com.example.boletin01.views.UserAvatar
import com.example.boletin01.views.UserNameInput

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Boletin01Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(paddingValues = innerPadding)
                }
            }
        }
    }
}

@Composable
fun MainScreen(paddingValues: PaddingValues = PaddingValues(0.dp)){

    //Guarda y recuerda el estado del scroll
    val scrollState = rememberScrollState()

    var userName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var selectedRole by rememberSaveable { mutableStateOf("Frontend") }
    var experience by rememberSaveable { mutableStateOf(1f) }
    var showSummary by rememberSaveable { mutableStateOf(false) }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
            .padding(horizontal = 16.dp, vertical = 8.dp) // Margen respecto a los bordes de la pantalla
            //Habilita el scroll vertical
            //Debe ir sí o sí tras el padding para que el contenido pase por debajo de las barras del sistema (si las hay)
            .verticalScroll(scrollState),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        HeaderBanner(
            title = "Hola Mundo"
        )
        ProfileHeader()
        UserNameInput(
            userName = userName,
            onNameChange = { userName = it }
        )
        RegisterForm(
            email = email,
            onEmailChange = { email = it }
        )
        RoleSelector(
            selectedRole,
            onOptionSelected = { selectedRole = it }
        )
        TechInterests()
        NotificationSettings()
        ExperienceSlider(
            experience,
            onExperienceChange = { experience = it }
        )

        Button(
            onClick = { showSummary = true },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Mostrar resumen")
        }

        // Composable que muestra todos los datos recopilados
        if (showSummary) {
            ProfileSummaryCard(
                userName = userName,
                email = email,
                role = selectedRole,
                experience = experience
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    Boletin01Theme {
        MainScreen()
    }
}