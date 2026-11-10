package com.example.practicaexamen

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen.databinding.ActivityErrorBinding

class ErrorActivity : AppCompatActivity() {
    private lateinit var binding: ActivityErrorBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityErrorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setUpListeners()

        Log.d("TAG", "B: created onCreate")
    }

    private fun goBackToLogin(){
        val access = Intent(this, MainActivity::class.java)
        startActivity(access)
    }

    private fun setUpListeners(){
        binding.tryAgainButton.setOnClickListener { goBackToLogin() }
    }

    override fun onStart(){
        super.onStart()
        Log.d("TAG", "B: called onStart")
    }

    override fun onResume(){
        super.onResume()
        Log.d("TAG", "B: called onResume - The Activity is visible and active!")
        //getString recupera una cadena de texto definida en strings.xml
        //Toast es un mensaje breve y no intrusivo que suele aparecer en la parte inferior de la pantalla
        getString(R.string.activity_b_toast)
    }

    override fun onPause(){
        super.onPause()
        Log.d("TAG", "B: called onPause - focusing on another Activity")
    }

    override fun onStop() {
        super.onStop()
        Log.d("TAG", "B: called onStop - The Activity is not visible anymore")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("TAG", "B: called onRestart - Coming back from being 'stopped'")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("TAG", "B: called onDestroy - The Activity is being destroyed")
    }
}