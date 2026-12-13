package com.example.practicaexamen02

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen02.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        configureEvents()
    }

    private fun processForm(){
        val name = binding.etName.text.toString().trim()
        val ticketsText = binding.etNumberTickets.text.toString()

        //Comprobamos que se haya pasado tanto nombre como cantidad de entradas
        if (name.isEmpty() || ticketsText.isEmpty()){
            Toast.makeText(this, "Rellena nombre y cantidad de entradas", Toast.LENGTH_SHORT).show()
            return
        }

        //Convierte el String de entradas a Int y comprueba que sea un numero positivo > 0
        val quantity = ticketsText.toIntOrNull() ?: 0
        if (quantity <= 0){
            Toast.makeText(this, "Introduce al menos 1 entrada", Toast.LENGTH_SHORT).show()
            return
        }

        val fareType = obtainFareName()
        val farePrice = obtainFarePrice()

        navigateToCalculation(name, quantity, fareType, farePrice)
    }

    //Traduce el RadioButton marcado a texto
    private fun obtainFareName(): String {
        //return when es la combinacion de devolver un valor de una expresion when directamente desde una funcion
        return when (binding.rgFare.checkedRadioButtonId){
            binding.rbStudent.id -> "Student"
            binding.rbVip.id -> "VIP"
            else -> "Normal"
        }
    }

    //Traduce el RadioButton marcado a precio
    private fun obtainFarePrice(): Double {
        //La condicion devuelve el id del RadioButton marcado
        //Devuelve el precio de la opcion cuyo id coincida con el devuelto por la condicion
        return when (binding.rgFare.checkedRadioButtonId){
            binding.rbStudent.id -> 5.0
            binding.rbVip.id -> 12.0
            else -> 8.0
        }
    }

    private fun navigateToCalculation(name: String, quantity: Int, fare: String, price: Double){
        intent = Intent(this, CalculationActivity::class.java)
        intent.putExtra("EXTRA_NAME", name)
        intent.putExtra("EXTRA_QUANTITY", quantity)
        intent.putExtra("EXTRA_FARE", fare)
        intent.putExtra("EXTRA_PRICE", price)

        startActivity(intent)
    }

    private fun configureEvents(){
        binding.btnNext.setOnClickListener {
            processForm()
        }
    }
}