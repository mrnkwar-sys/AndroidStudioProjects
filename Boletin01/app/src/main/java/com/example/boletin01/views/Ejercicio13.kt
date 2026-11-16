package com.example.boletin01.views

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.boletin01.MainScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DevConnectApp(
    isDarkMode: Boolean = false,
    onThemeChange: (Boolean) -> Unit = {}
){
    //Controla la visibilidad del dialogo
    var showDialog by remember { mutableStateOf(false) }

    //Guardamos los estados del formulario para poder reiniciarlos desde el dialogo
    var userName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var selectedRole by rememberSaveable { mutableStateOf("Frontend") }
    var experience by rememberSaveable { mutableStateOf(0f) }

    //Estado del snackbar y alcance de las corrutinas
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        },
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primaryContainer,
                shadowElevation = 4.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ){
                    Text(
                        text = "DevConnect",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = if (isDarkMode) "Oscuro" else "Claro",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Switch(
                            checked = isDarkMode,
                            onCheckedChange = onThemeChange
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    showDialog = true
                }
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Reiniciar formulario"
                )
            }
        }
    ) {
        innerPadding ->
        MainScreen(
            paddingValues = innerPadding,
            userName = userName,
            onNameChange = { userName = it },
            email = email,
            onEmailChange = { email = it },
            selectedRole = selectedRole,
            onRoleSelected = { selectedRole = it },
            experience = experience,
            onExperienceChange = { experience = it },
            //Lanza la corrutina para mostrar el snackbar
            onShowSnackbar = {
                scope.launch {
                    snackbarHostState.showSnackbar("Perfil guardado correctamente")
                }
            }
        )

        if (showDialog){
            AlertDialog(
                onDismissRequest = {
                    //Se ejecuta si el usuario pulsa fuera del dialogo o el boton Atras
                    showDialog = false
                },
                title = {
                    Text(text = "¿Reiniciar formulario?")
                },
                text = {
                    Text(text = "Se perderán todos los datos introducidos")
                },
                confirmButton = {
                    TextButton(
                        //Restablece los estados a los valores iniciales
                        onClick = {
                            userName = ""
                            email = ""
                            selectedRole = "Frontend"
                            experience = 0f

                            //Cierra el dialogo
                            showDialog = false
                        }
                    ) {
                        Text("Sí")
                    }
                },
                dismissButton = {
                    TextButton(
                        //Cierra el dialogo sin borrar nada
                        onClick = {
                            showDialog = false
                        }
                    ){
                        Text("No")
                    }
                }
            )
        }
    }
}