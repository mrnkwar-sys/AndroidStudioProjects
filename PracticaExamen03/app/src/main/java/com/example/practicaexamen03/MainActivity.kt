package com.example.practicaexamen03

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.practicaexamen03.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configureSelect()
        configureEvents()
    }

    //Rellena el Spinner (desplegable)
    private fun configureSelect(){
        val destinationOptions = listOf("Local", "Nacional", "Internacional")

        //Crea el adaptador pasandole this (contexto),
        //android.R.layout.simple_spinner_item es el diseno visual por defecto de Android para mostrar la opcion seleccionada cuando el desplegable esta cerrado
        //La lista de opciones destinationOptions
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, destinationOptions)

        //Define el diseno que tendran las filas cuando el usuario pulse el desplegable y se abra la lista
        adapter.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)

        //Conecta el adaptador ya configurado al Spinner del XML para rellenarlo
        binding.spDestination.adapter = adapter
    }

    //Devuelve la tarifa correspondiente segun el precio seleccionado
    private fun obtainFare(destinationSelected: String): Double {
        return when (destinationSelected){
            "Local" -> 5.0
            "Nacional" -> 10.0
            else -> 20.0
        }
    }

    private fun processForm(){
        val sender = binding.etSender.text.toString().trim()
        val weightText = binding.etWeight.text.toString()

        if (sender.isEmpty() || weightText.isEmpty()){
            Toast.makeText(this, "Por favor, rellene todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val weight = weightText.toDoubleOrNull() ?: 0.0

        if (weight <= 0.0){
            Toast.makeText(this, "El paquete no puede tener un peso nulo", Toast.LENGTH_SHORT).show()
            return
        }

        //Asi se lee el texto seleccionado actualmente en el Spinner
        val destinationSelected = binding.spDestination.selectedItem.toString()
        val farePrice = obtainFare(destinationSelected)

        navigateToCalculations(sender, weight, destinationSelected, farePrice)
    }

    private fun navigateToCalculations(sender: String, weight: Double, destination: String, price: Double){
        intent = Intent(this, CalculationsDeliveryActivity::class.java)
        intent.putExtra("EXTRA_NAME", sender)
        intent.putExtra("EXTRA_WEIGHT", weight)
        intent.putExtra("EXTRA_DESTINATION", destination)
        intent.putExtra("EXTRA_BASE_FARE", price)

        startActivity(intent)
    }

    private fun configureEvents(){
        binding.btnCalculateDelivery.setOnClickListener {
            processForm()
        }
    }
}