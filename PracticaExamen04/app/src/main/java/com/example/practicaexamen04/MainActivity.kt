package com.example.practicaexamen04

import android.content.Intent
import android.net.ConnectivityManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.getSystemService
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen04.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        comprobarConexionInternet()
        configurarEventos()
    }

    private fun comprobarConexionInternet(){
        //Se pide el servicio ConnectivityManager al contexto (this)
        val connectivity = this.getSystemService<ConnectivityManager>()

        //Se comprueba si existe una red activa (si es distinto de null, hay conexion)
        val hayRed = connectivity?.activeNetwork != null

        //Si no hay red activa, se notifica con Toast
        if (!hayRed){
            Toast.makeText(this, "No hay conexion a Internet disponible", Toast.LENGTH_SHORT).show()
        }
    }

    private fun procesarFormulario(){
        var nombre = binding.etNombre.text.toString().trim()
        var diasText = binding.etDias.text.toString()

        if (nombre.isEmpty() || diasText.isEmpty()){
            Toast.makeText(this, "Por favor, rellene todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        var diasAlquiler = diasText.toIntOrNull() ?: 0

        if (diasAlquiler <= 0){
            Toast.makeText(this, "Debe alquilar el vehiculo al menos 1 dia", Toast.LENGTH_SHORT).show()
            return
        }

        var nombreVehiculo = obtenerNombreVehiculo()
        var tarifa = obtenerPrecioVehiculo()

        enviarDatos(nombre, diasAlquiler, nombreVehiculo, tarifa)
    }

    private fun obtenerNombreVehiculo(): String {
        return when (binding.rgTipoVehiculo.checkedRadioButtonId){
            binding.rbTurismo.id -> "Turismo"
            binding.rbSuv.id -> "SUV"
            binding.rbFurgoneta.id -> "Furgoneta"
            else -> "Otro"
        }
    }

    private fun obtenerPrecioVehiculo(): Double {
        return when (binding.rgTipoVehiculo.checkedRadioButtonId){
            binding.rbTurismo.id -> 40.0
            binding.rbSuv.id -> 60.0
            binding.rbFurgoneta.id -> 80.0
            else -> 50.0
        }
    }

    private fun enviarDatos(nombre: String, dias: Int, nombreVehiculo: String, tarifa: Double){
        intent = Intent(this, ResumenActivity::class.java)
        intent.putExtra("EXTRA_NOMBRE", nombre)
        intent.putExtra("EXTRA_DIAS", dias)
        intent.putExtra("EXTRA_NOMBRE_VEHICULO", nombreVehiculo)
        intent.putExtra("EXTRA_TARIFA", tarifa)

        startActivity(intent)
    }

    private fun configurarEventos(){
        binding.btnContinuar.setOnClickListener {
            procesarFormulario()
        }
    }
}