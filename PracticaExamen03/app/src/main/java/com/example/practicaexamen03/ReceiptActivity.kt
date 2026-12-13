package com.example.practicaexamen03

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen03.databinding.ActivityReceiptBinding

class ReceiptActivity : AppCompatActivity() {
    private lateinit var binding: ActivityReceiptBinding

    private var name: String = ""
    private var details: String = ""
    private var addition: Double = 0.0
    private var total: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityReceiptBinding.inflate(layoutInflater)
        setContentView(binding.root)

        receiveData()
        showData()
        configureEvents()
    }

    private fun receiveData(){
        name = intent.getStringExtra("EXTRA_NAME") ?: ""
        details = intent.getStringExtra("EXTRA_DETAILS") ?: ""
        addition = intent.getDoubleExtra("EXTRA_ADDITION", 0.0)
        total = intent.getDoubleExtra("EXTRA_TOTAL", 0.0)
    }

    private fun showData(){
        binding.tvReceiptName.text = "Remitente: $name"
        binding.tvReceiptDestination.text = "$details"
        binding.tvReceiptAddition.text = "Coste extra por sobrepeso: %.2f".format(addition)
        binding.tvReceiptTotal.text = "Coste total: %.2f".format(total)
    }

    private fun configureEvents(){
        binding.btnNewDelivery.setOnClickListener {
            finish()
        }
    }
}