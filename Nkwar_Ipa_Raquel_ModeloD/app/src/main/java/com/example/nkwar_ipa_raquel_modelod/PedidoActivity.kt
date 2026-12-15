package com.example.nkwar_ipa_raquel_modelod

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.nkwar_ipa_raquel_modelod.databinding.ActivityPedidoBinding

class PedidoActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPedidoBinding

    private var numeroMesa = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityPedidoBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    private fun recibirDatos(){
        numeroMesa = intent.getIntExtra("EXTRA_MESA_NUMERO", 0)
    }

    private fun mostrarDatos(){
        binding.tvNumeroMesa.text = "Mesa $numeroMesa"
    }

    private fun obtenerPrecios(comida: String): Double {
        return when (comida){
            "Café" -> 1.5
            "Tostada" -> 1.0
            else -> 2.5
        }
    }

    private fun procesarFormulario(){
        val comensalesText = binding.etComensales.text.toString()

        if (comensalesText.isEmpty()) {
            Toast.makeText(this, "Por favor, indique el número de comensales", Toast.LENGTH_SHORT).show()
            return
        }

        val comensales = comensalesText.toIntOrNull() ?: 0

        if (comensales !in 1..<4){
            Toast.makeText(this, "No puede haber menos de 1 comensal ni más de 4", Toast.LENGTH_SHORT).show()
            return
        }

        navegarAInicio()
    }

    private fun navegarAInicio(){
        binding.btnRegistrarPedido.setOnClickListener {
            finish()
        }
    }
}