package com.example.practicaexamen

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen.databinding.ActivityWelcomeBinding

class WelcomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityWelcomeBinding
    //Para poder mostrar de nuevo el nombre del usuario en la siguiente pantalla es necesario volver a guardarlo en esta
    //Para ello, declaramos una variable reconocible en toda la clase
    private var userName: String? = null

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityWelcomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Le damos el valor a dicha variable
        userName = intent.getStringExtra(MainActivity.EXTRA_USER)

        setUi()
        setUpListeners()
    }

    private fun setUi() {
        binding.welcomeText.text = "Welcome, $userName!"
    }

    private fun setUpListeners(){
        binding.continueButton.setOnClickListener { showMenu() }
    }

    private fun showMenu(){
        val access = Intent(this, MenuActivity::class.java).apply {
            //La recogemos en un putExtra para poder mostrarla en la siguiente pantalla
            putExtra(MainActivity.EXTRA_USER, userName)
        }
        startActivity(access)
    }
}