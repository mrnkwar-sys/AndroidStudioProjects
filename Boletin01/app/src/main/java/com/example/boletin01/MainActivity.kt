package com.example.boletin01

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.boletin01.ui.theme.Boletin01Theme
import com.example.boletin01.views.DevConnectApp
import com.example.boletin01.views.DevDirectoryScreen
import com.example.boletin01.views.ExperienceSlider
import com.example.boletin01.views.HeaderBanner
import com.example.boletin01.views.NotificationSettings
import com.example.boletin01.views.ProfileHeader
import com.example.boletin01.views.ProfileSummaryCard
import com.example.boletin01.views.RegisterForm
import com.example.boletin01.views.RoleSelector
import com.example.boletin01.views.SubmitButton
import com.example.boletin01.views.TechInterests
import com.example.boletin01.views.UserNameInput

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isDarkMode by remember { mutableStateOf(false) }

            Boletin01Theme(darkTheme = isDarkMode) {
                DevConnectApp(
                    isDarkMode = isDarkMode,
                    onThemeChange = { isDarkMode = it }
                )
            }
        }
    }
}

@Composable
fun MainScreen(
    paddingValues: PaddingValues = PaddingValues(0.dp),
    userName: String,
    onNameChange: (String) -> Unit,
    email: String,
    onEmailChange: (String) -> Unit,
    selectedRole: String,
    onRoleSelected: (String) -> Unit,
    experience: Float,
    onExperienceChange: (Float) -> Unit,
    onShowSnackbar: () -> Unit = {}
){
    //Guarda y recuerda el estado del scroll
    val scrollState = rememberScrollState()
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
            onNameChange = onNameChange
        )
        RegisterForm(
            email = email,
            onEmailChange = onEmailChange
        )
        RoleSelector(
            selectedRole,
            onOptionSelected = onRoleSelected
        )
        TechInterests()
        NotificationSettings()
        ExperienceSlider(
            experience,
            onExperienceChange = onExperienceChange
        )

        SubmitButton(
            enabled = userName.isNotBlank() && email.isNotBlank(),
            onClick = {
                onShowSnackbar()
            }
        )

        Button(
            onClick = {
                showSummary = true
                onShowSnackbar()
            },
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

        DevDirectoryScreen(
            modifier = Modifier.height(400.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    Boletin01Theme {
        DevConnectApp()
    }
}