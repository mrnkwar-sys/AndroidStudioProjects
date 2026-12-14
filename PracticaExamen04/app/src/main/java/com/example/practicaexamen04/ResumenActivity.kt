package com.example.practicaexamen04

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen04.databinding.ActivityResumenBinding

class ResumenActivity : AppCompatActivity() {
    private lateinit var binding: ActivityResumenBinding

    private var nombre: String = ""
    private var dias: Int = 0
    private var nombreVehiculo: String = ""
    private var tarifa: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityResumenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        recibirDatos()
        mostrarInfo()
        configurarEventoInfo()
        configurarEventosAlquiler()
    }

    private fun recibirDatos(){
        nombre = intent.getStringExtra("EXTRA_NOMBRE") ?: "Usuario"
        dias = intent.getIntExtra("EXTRA_DIAS", 0)
        nombreVehiculo = intent.getStringExtra("EXTRA_NOMBRE_VEHICULO") ?: "Vehiculo"
        tarifa = intent.getDoubleExtra("EXTRA_TARIFA", 0.0)
    }

    private fun calcularPrecioTotal(){
        var subtotal = dias*tarifa
        var iva = subtotal*0.21
        var importeTotal = subtotal + iva

        enviarInfo(importeTotal)
    }

    private fun mostrarInfo(){
        binding.tvNombre.text = "Nombre: $nombre"
        binding.tvTipoVehiculo.text = "Tipo de Vehiculo: $nombreVehiculo"
        binding.tvDias.text = "Dias alquilado: $dias"
    }

    private fun enviarInfo(importe: Double){
        intent = Intent(this, AlquilerActivity::class.java)
        intent.putExtra("EXTRA_IMPORTE_TOTAL", importe)

        startActivity(intent)
        finish()
    }

    private fun configurarEventoInfo(){
        binding.btnSolicitarInfo.setOnClickListener {
            binding.tvExtraInfo?.text = "https://www.alquilerflota.es/$nombreVehiculo"
            binding.tvExtraInfo?.visibility = View.VISIBLE
        }
    }

    private fun configurarEventosAlquiler(){
        binding.btnValidar.setOnClickListener {
            calcularPrecioTotal()
        }
    }
}