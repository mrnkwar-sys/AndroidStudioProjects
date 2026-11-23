package com.example.boletin02

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.boletin02.ui.theme.Boletin02Theme
import com.example.boletin02.views.AlternadorTema
import com.example.boletin02.views.CambiarColor
import com.example.boletin02.views.CitaDelDia
import com.example.boletin02.views.Contador
import com.example.boletin02.views.FrasesAleatorias
import com.example.boletin02.views.GaleriaSimple
import com.example.boletin02.views.PresentationCard
import com.example.boletin02.views.SaludoScreen
import com.example.boletin02.views.TarjetaPerfilInteractiva
import com.example.boletin02.views.TextoAjustable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Boletin02Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(innerPadding)
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    paddingValues: PaddingValues = PaddingValues(0.dp)
){
    val scrollState = rememberScrollState()
    Column( modifier = Modifier
        .fillMaxSize()
        .padding(paddingValues)
        .padding(horizontal = 16.dp, vertical = 8.dp) // Margen respecto a los bordes de la pantalla
        //Habilita el scroll vertical
        //Debe ir sí o sí tras el padding para que el contenido pase por debajo de las barras del sistema (si las hay)
        .verticalScroll(scrollState),
    verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SaludoScreen()
        PresentationCard()
        FrasesAleatorias()
        CambiarColor()
        TarjetaPerfilInteractiva()
        Contador()
        TextoAjustable()
        AlternadorTema()
        GaleriaSimple()
        CitaDelDia()
    }
}
