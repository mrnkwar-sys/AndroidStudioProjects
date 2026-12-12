package com.example.practicaexamen01

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen01.databinding.ActivityMainBinding
import kotlin.jvm.java

class MainActivity : AppCompatActivity() {
    //Permite declarar una propiedad sin inicializarla en el constructor
    //Solo funciona con var y no anulables
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Rellena toda la pantalla hasta los bordes
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        configureEvents()
    }

    //Gestiona el click del boton
    private fun configureEvents(){
        binding.sendDataButton.setOnClickListener {
            processForm()
        }
    }

    //Funcion para validar y extraer los datos de los EditText
    private fun processForm() {
        //Toma el texto del EditText, lo convierte a String y le quita los posibles espacios antes y despues del nombre
        val name = binding.nameInput.text.toString().trim()
        val balanceText = binding.balanceInput.text.toString()
        val loanText = binding.amountInput.text.toString()

        //Comprueba que ninguno de los valores introducidos sea una cadena vacia
        if (name.isEmpty() || balanceText.isEmpty() || loanText.isEmpty()){
            Toast.makeText(this, "Por favor, rellena todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        //toDoubleOrNull() convierte una String en un valor Double
        //Si la cadena no representa un numero valido, devuelve Null
        //Si devuelve Null, se le da el valor 0.0
        val bankBalance = balanceText.toDoubleOrNull() ?: 0.0
        val amountLoan = loanText.toDoubleOrNull() ?: 0.0

        goToCalculationScreen(name, bankBalance, amountLoan)
    }

    //Construye el Intent explicito y navega a la pantalla para los calculos
    private fun goToCalculationScreen(name: String, balance: Double, loan: Double){
        val intent = Intent(this, CalculationActivity::class.java)
        intent.putExtra("EXTRA_NAME", name)
        intent.putExtra("EXTRA_BALANCE", balance)
        intent.putExtra("EXTRA_LOAN", loan)
        startActivity(intent)
    }
}