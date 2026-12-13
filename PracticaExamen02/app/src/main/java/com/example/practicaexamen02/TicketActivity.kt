package com.example.practicaexamen02

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen02.databinding.ActivityTicketBinding

class TicketActivity : AppCompatActivity() {
    private lateinit var binding: ActivityTicketBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTicketBinding.inflate(layoutInflater)
        setContentView(binding.root)

        loadSummary()
        configureEvents()
    }

    private fun loadSummary(){
        val name = intent.getStringExtra("EXTRA_NAME") ?: ""
        val summaryTickets = intent.getStringExtra("EXTRA_SUMMARY_TICKETS") ?: ""
        val discount = intent.getDoubleExtra("EXTRA_DISCOUNT", 0.0)
        val total = intent.getDoubleExtra("EXTRA_TOTAL", 0.0)

        binding.tvNameTicket.text = "Titular: $name"
        binding.tvTicketsTicket.text = "Entradas: $summaryTickets"
        binding.tvDiscountTicket.text = "Descuento aplicado: %.2f".format(discount)
        binding.tvTotalTicket.text = "Total a pagar: %.2f".format(total)
    }

    private fun configureEvents(){
        binding.btnFinish.setOnClickListener {
            //Vuelve directamente a MainActivity porque CalculationActivity ya tenia finish()
            finish()
        }
    }
}