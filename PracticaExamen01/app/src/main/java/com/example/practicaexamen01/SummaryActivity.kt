package com.example.practicaexamen01

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practicaexamen01.databinding.ActivitySummaryBinding

class SummaryActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySummaryBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySummaryBinding.inflate(layoutInflater)

        setContentView(binding.root)

        loadSummary()
        configureEvents()
    }

    private fun loadSummary(){
        val name = intent.getStringExtra("EXTRA_NAME") ?: ""
        val totalRefund = intent.getDoubleExtra("EXTRA_TOTAL_REFUNDED", 0.0)
        val interests = intent.getDoubleExtra("EXTRA_INTERESTS", 0.0)
        val newBalance = intent.getDoubleExtra("EXTRA_NEW_BALANCE", 0.0)

        binding.tvNameSummary.text = "Titular: $name"
        binding.tvInterestsSummary.text = "Intereses aplicados: $interests"
        //% Marca el inicio del hueco donde se va a insertar la variable dentro de .format()
        //.2 Indica que se quiere redondear el numero a 2 decimales
        //f Significa floating-point (numero decimal). Si fuera entero seria %d y si fuera String, %s
        binding.tvTotalSummary.text = "Total a devolver: %.2f euros".format(totalRefund)
        binding.tvFinalBalanceSummary.text = "Saldo tras ingreso: %.2f euros".format(newBalance)
    }

    private fun configureEvents(){
        binding.btnGoBackStart.setOnClickListener {
            //Destruye ResumenActivity y regresa a la anterior en el stack
            finish()
        }
    }
}