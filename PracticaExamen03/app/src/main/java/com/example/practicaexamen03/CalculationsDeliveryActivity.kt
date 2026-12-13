package com.example.practicaexamen03

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen03.databinding.ActivityCalculationsDeliveryBinding

class CalculationsDeliveryActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCalculationsDeliveryBinding

    private var name: String = ""
    private var weight: Double = 0.0
    private var destination: String = ""
    private var baseFare: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCalculationsDeliveryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        receiveData()
        showData()
        configureEvents()
    }

    private fun receiveData(){
        name = intent.getStringExtra("EXTRA_NAME") ?: "Cliente"
        weight = intent.getDoubleExtra("EXTRA_WEIGHT", 0.0)
        destination = intent.getStringExtra("EXTRA_DESTINATION") ?: ""
        baseFare = intent.getDoubleExtra("EXTRA_BASE_FARE", 0.0)
    }

    private fun showData(){
        binding.tvReceivedName.text = "Remitente: $name"
        binding.tvPackageData.text = "Destino: $destination | Peso del paquete: $weight"

        if (weight > 5){
            binding.tvAdditionalInfo.text = "Se le aplicara recargo por sobrepeso (>5kg)"
        } else {
            binding.tvAdditionalInfo.text = "No se le aplicara recargo por sobrepeso"
        }
    }

    private fun doCalculationsAndSend(){
        val extraFare = if (weight > 5) (weight-5.0)*2.0 else 0.0
        val total = baseFare + extraFare

        intent = Intent(this, ReceiptActivity::class.java)
        intent.putExtra("EXTRA_NAME", name)
        intent.putExtra("EXTRA_DETAILS", "$destination ($weight kg)")
        intent.putExtra("EXTRA_ADDITION", extraFare)
        intent.putExtra("EXTRA_TOTAL", total)

        startActivity(intent)
        finish()
    }

    private fun configureEvents(){
        binding.btnConfirmDelivery.setOnClickListener {
            doCalculationsAndSend()
        }
    }
}