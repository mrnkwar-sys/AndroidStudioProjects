package com.example.examen_maria_raquel_nkwar

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Switch
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.examen_maria_raquel_nkwar.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    companion object {
        private const val NOMBRE = "nombreSolicitante"
        private const val DINERO = "dineroPrestamo"
        private const val MESES = "mesesSeleccionados"
    }
    private var mesIndicado = "12 meses"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setUpListeners()
    }

    //Maneja los eventos desencadenados al hacer click
    private fun setUpListeners(){
        binding.continuarBoton.setOnClickListener {
            val cantidadIndicada = stringToInt(binding.etEditPrestamo.text.toString())
            val nombreIndicado = binding.etEditNombre.text.toString().trim()
            if (manejarDatos(nombreIndicado, cantidadIndicada)){
                val intent = Intent(this, EvaluacionActivity::class.java).apply {
                    putExtra(NOMBRE, nombreIndicado)
                    putExtra(DINERO, cantidadIndicada)
                    putExtra(MESES, mesSeleccionado())
                }
                startActivity(intent)
            }
        }
    }

    //Comprueba que el nombre insertado no esta vacío
    private fun nombreRellenado(): Boolean{
        val nombreIndicado = binding.etEditNombre.text.toString().trim()
        var nombreRelleno = true
        if (nombreIndicado.isEmpty()){
            Toast.makeText(this, "Indica tu nombre", Toast.LENGTH_SHORT).show()
            nombreRelleno = false
        }
        return nombreRelleno
    }

    //Comprueba si la cantidad insertada por el usuario es adecuada
    private fun cantidadRellenada(): Boolean {
        val cantidadIndicada = binding.etEditNombre.text.toString()
        var cantidadRellena = true
        if (stringToInt(cantidadIndicada) <= 0 || cantidadIndicada.isEmpty()){
            Toast.makeText(this, "Indica la cantidad del préstamo adecuada", Toast.LENGTH_SHORT).show()
            cantidadRellena = false
        }
        return cantidadRellena
    }

    //Devuelve el valor del mes seleccionado
    private fun mesSeleccionado(): String {
        binding.Meses.setOnCheckedChangeListener { radioGroup, i ->
            when (i) {
                R.id.doceMesesRadio -> mesIndicado = "12 meses"
                R.id.veinteCuatroMesesRadio -> mesIndicado = "24 meses"
                R.id.treintaSeisMesesRadio -> mesIndicado = "36 meses"
            }
        }
        return mesIndicado
    }

    //Devuelve True si los datos cumplen las condiciones de entrada
    private fun manejarDatos(nombre: String, dinero: Number): Boolean {
        return nombreRellenado() && cantidadRellenada()
    }

    //Convierte un String en un Int
    private fun stringToInt(cantidad: String): Int {
        var prestamo = 0
        if (cantidad.trim().isNotEmpty()){
            prestamo = cantidad.toInt()
        }
        return prestamo
    }
}
