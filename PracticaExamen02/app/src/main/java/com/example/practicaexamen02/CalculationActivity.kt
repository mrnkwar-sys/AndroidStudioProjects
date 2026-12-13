package com.example.practicaexamen02

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen02.databinding.ActivityCalculationBinding

class CalculationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCalculationBinding

    //Variables para guardar los datos recibidos
    private var userName: String = ""
    private var quantityTickets: Int = 0
    private var fareName: String = ""
    private var farePrice: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCalculationBinding.inflate(layoutInflater)

        setContentView(binding.root)

        receiveData()
        showDataIntroduced()
        configureEvents()
    }

    //Recupera los datos del Intent anterior
    private fun receiveData(){
        userName = intent.getStringExtra("EXTRA_NAME") ?: "Cliente"
        quantityTickets = intent.getIntExtra("EXTRA_QUANTITY", 0)
        fareName = intent.getStringExtra("EXTRA_FARE") ?: "Normal"
        farePrice = intent.getDoubleExtra("EXTRA_PRICE", 0.0)
    }

    //Muestra la informacion introducida en la pantalla anterior
    private fun showDataIntroduced(){
        binding.tvClient.text = "Hola, $userName"
        binding.tvSelectionDetails.text = "Entradas: $quantityTickets | Tarifa: $fareName"

        if (quantityTickets >= 4){
            binding.tvDiscountWarning.text = "Se le aplicara descuento por grupo"
        } else {
            binding.tvDiscountWarning.text = "No se le aplicara descuento por grupo"
        }
    }

    private fun doCalculationsAndSend(){
        val subtotal = quantityTickets * farePrice
        val discount = if (quantityTickets >= 4) subtotal*0.10 else 0.0
        val finalTotal = subtotal - discount

        intent = Intent(this, TicketActivity::class.java)
        intent.putExtra("EXTRA_NAME", userName)
        intent.putExtra("EXTRA_SUMMARY_TICKETS", "$quantityTickets x $fareName")
        intent.putExtra("EXTRA_DISCOUNT", discount)
        intent.putExtra("EXTRA_TOTAL", finalTotal)

        startActivity(intent)
        //Quitamos la pantalla intermedia de la pila al finalizar
        finish()
    }

    private fun configureEvents(){
        binding.btnConfirmPurchase.setOnClickListener {
            doCalculationsAndSend()
        }
    }
}