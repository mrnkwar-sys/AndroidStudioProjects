package com.example.boletin01.views

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun UserNameInput(userName: String, onNameChange: (String) -> Unit){
    OutlinedTextField(
        value = userName,
        onValueChange = onNameChange,
        label = { Text("Nombre") },
        modifier = Modifier.fillMaxWidth()
    )

    Text("¡Hola, $userName!")
}