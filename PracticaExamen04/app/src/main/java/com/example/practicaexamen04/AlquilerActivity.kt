package com.example.practicaexamen04

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen04.databinding.ActivityAlquilerBinding

class AlquilerActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAlquilerBinding
    private var importe: Double = 0.0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityAlquilerBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recibirImporte()
        mostrarInfo()
        configurarEvento()
    }

    private fun recibirImporte(){
        importe = intent.getDoubleExtra("EXTRA_IMPORTE_TOTAL", 0.0)
    }

    private fun mostrarInfo(){
        binding.tvImporte.text = "Importe Total: %.2f".format(importe)
    }

    private fun configurarEvento(){
        binding.btnVolverInicio.setOnClickListener {
            finish()
        }
    }
}