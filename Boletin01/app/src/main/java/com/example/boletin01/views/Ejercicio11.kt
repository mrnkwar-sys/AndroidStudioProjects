package com.example.boletin01.views

import android.widget.Toast
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

@Composable
fun SubmitButton(enabled: Boolean, onClick: () -> Unit) {

    val context = LocalContext.current

    Button(
        enabled = enabled,
        onClick = {
            Toast.makeText(context, "Perfil guardado correctamente", Toast.LENGTH_SHORT).show()
            onClick()
        },
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black,
            contentColor = Color.White
        )
    ) {
        Text("Enviar")
    }
}