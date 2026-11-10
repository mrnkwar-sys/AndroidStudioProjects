package com.example.primeraapp26

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.primeraapp26.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private val TAG = ":::tag"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "A: onCreate creado")
        enableEdgeToEdge()
        val binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

 //       val boton = findViewById<Button>(R.id.miBoton)
    //     boton.text = "Haz click aquí"
        binding.miBoton.text="Haz click aquí"
        binding.miBoton.setOnClickListener {
            val toast = Toast.makeText(
                applicationContext,
                "¡Me has pulsado!",
                Toast.LENGTH_SHORT
            ).show()
            val intento = Intent(this, WelcomeActivity::class.java)
            startActivity(intento)
        }
        //Explícito
        binding.buttonSend?.setOnClickListener {
            val mensaje = binding.editTextMessage?.text.toString()
            val intento= Intent(this, WelcomeActivity::class.java).apply {
                putExtra("MENSAJE_EXTRA", mensaje)
            }
            startActivity(intento)
        }

        //Implícito
        binding.buttonOpenBrowser?.setOnClickListener {
            val webpage: Uri = "https://www.google.com".toUri()
            val intento = Intent(Intent.ACTION_VIEW, webpage)
            startActivity(intento)
        }

        binding.dialogButton?.setOnClickListener {
            requestPermissions(arrayOf(android.Manifest.permission.CAMERA), 1001)
        }

        val activityContext = this
        val appContext = applicationContext

        Log.d("DEMO", "Activity: $activityContext") //Cambia la dirección en memoria
        Log.d("DEMO", "App: $appContext") //Mantiene la misma dirección

    }

    override fun onStart(){
        super.onStart()
        Log.d(TAG, "A: onStart llamado")
    }

    override fun onResume(){
        super.onResume()
        Log.d(TAG, "A: onResume llamado - ¡La Activity es visible y activa!")
    }

    override fun onPause(){
        super.onPause()
        Log.d(TAG, "A: onPause llamado - Otra Activity toma el foco")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "A: onStop llamado - La Activity ya no es visible")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "A: onRestart llamado - Volviendo de estar 'stopped'")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "A: onDestroy llamado - La Activity está siendo destruida")
    }

//    override fun onStop() {
//        super.onStop()
//        Log.d(":::tag", "Estoy en onStop")
//        setContentView(R.layout.stop)
//    }
}