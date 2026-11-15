package com.example.boletin01.views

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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.boletin01.MainScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DevConnectApp(){
    //Controla la visibilidad del dialogo
    var showDialog by remember { mutableStateOf(false) }

    //Guardamos los estados del formulario para poder reiniciarlos desde el dialogo
    var userName by rememberSaveable { mutableStateOf("") }
    var email by rememberSaveable { mutableStateOf("") }
    var selectedRole by rememberSaveable { mutableStateOf("Frontend") }
    var experience by rememberSaveable { mutableStateOf(0f) }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primaryContainer,
                shadowElevation = 4.dp
            ) {
                Text(
                    text = "DevConnect",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier
                        //Evita que la barra de hora/bateria tape el texto
                        .statusBarsPadding()
                        .padding(16.dp)
                )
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
            onExperienceChange = { experience = it }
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