package com.example.nkwar_ipa_raquel_modelod

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.nkwar_ipa_raquel_modelod.databinding.ActivityCobroServicioBinding
import com.example.nkwar_ipa_raquel_modelod.databinding.ActivityPedidoBinding

class CobroServicioActivity : AppCompatActivity() {
    private lateinit var binding: ActivityCobroServicioBinding

    private var importe = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityCobroServicioBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recibirDatos()
        mostrarDatos()
        configurarEvento()
    }

    private fun recibirDatos(){
        importe = intent.getDoubleExtra("EXTRA_IMPORTE", 0.0)
    }

    private fun mostrarDatos(){
        binding.tvImporteTotal.text = "Importe: %.2f".format(importe)
    }

    private fun configurarEvento(){
        binding.btnVolverInicio.setOnClickListener {
            finish()
        }

        binding.btnCancelar.setOnClickListener {
            finish()
        }
    }
}