package com.example.practicaexamen01

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen01.databinding.ActivityCalculationBinding
import kotlin.jvm.java

class CalculationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCalculationBinding

    //Variables para guardar los datos recibidos
    private var clientName: String = ""
    private var availableBalance: Double = 0.0
    private var amountRequested: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityCalculationBinding.inflate(layoutInflater)

        setContentView(binding.root)

        receiveData()
        showPreviousData()
        configureEvents()
    }

    //Recupera los datos del Intent anterior
    private fun receiveData(){
        clientName = intent.getStringExtra("EXTRA_NAME") ?: "Cliente"
        availableBalance = intent.getDoubleExtra("EXTRA_BALANCE", 0.0)
        amountRequested = intent.getDoubleExtra("EXTRA_LOAN", 0.0)
    }

    //Muestra la informacion introducida en la pantalla anterior
    private fun showPreviousData(){
        binding.tvGreeting.text = "Hola, $clientName"
        binding.tvRequestedInfo.text = "Solicitas: $amountRequested euros (Saldo actual: $availableBalance euros)"
    }

    //Configura el boton para calcular y pasar a la siguiente pantalla
    private fun configureEvents(){
        binding.btnCalculateSummary.setOnClickListener {
            doCalculationsAndSend()
        }
    }

    //Logica de negocio
    private fun doCalculationsAndSend(){
        //Si tiene al menos el 20% del prestamos en el banco, interes del 5%
        //Si no, 10%
        val interestRates = if (availableBalance >= amountRequested * 0.20) 0.05 else 0.10
        val interests = amountRequested * interestRates
        val totalRefunded = amountRequested + interests
        val newBalance = availableBalance - amountRequested

        val intentSummary = Intent(this, SummaryActivity::class.java)
        intentSummary.putExtra("EXTRA_NAME", clientName)
        intentSummary.putExtra("EXTRA_TOTAL_REFUNDED", totalRefunded)
        intentSummary.putExtra("EXTRA_INTERESTS", interests)
        intentSummary.putExtra("EXTRA_NEW_BALANCE", newBalance)

        startActivity(intentSummary)

        //Opcional: elimina esta pantalla de la pila al avanzar al resumen
        //finish()
    }
}