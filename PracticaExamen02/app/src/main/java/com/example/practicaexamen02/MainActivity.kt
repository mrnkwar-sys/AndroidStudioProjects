package com.example.practicaexamen02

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

    }

    private fun obtainFareName(): String {
        
    }
}