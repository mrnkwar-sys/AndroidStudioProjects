package com.example.practicaexamen

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    companion object {
        private const val USERNAME_VALID = "admin"
        private const val PASSWORD_VALID = "1234"
        const val EXTRA_USER = "user"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setUpListeners()
        Log.d("TAG", "A: created onCreate")
    }

    private fun setUpListeners(){
        binding.accessButton.setOnClickListener {
            handleLogin()
        }
    }

    //Manda al usuario a la vista de error o de bienvenida dependiendo de si las credenciales son correctas o no
    private fun handleLogin(){
        val userIntroduced = binding.userEditText.text.toString().trim()
        val passwordIntroduced = binding.passwordEditText.text.toString().trim()

        if (isValidCredentials(userIntroduced, passwordIntroduced)){
            navigateToWelcome(userIntroduced)
        } else {
            navigateToError()
        }
    }

    //Comprobar si el usuario y contrasena son validos
    private fun isValidCredentials(user: String, password: String): Boolean{
        return user == USERNAME_VALID && password == PASSWORD_VALID
    }

    //Lleva al usuario a la vista de bienvenida y manda su nombre
    private fun navigateToWelcome(user: String){
        val access = Intent(this, WelcomeActivity::class.java).apply {
            putExtra(EXTRA_USER, user)
        }
        startActivity(access)
    }

    //Lleva al usuario a la vista de error
    private fun navigateToError(){
        val access = Intent(this, ErrorActivity::class.java)
        startActivity(access)
    }

    override fun onStart(){
        super.onStart()
        Log.d("TAG", "A: called onStart")
    }

    override fun onResume(){
        super.onResume()
        Log.d("TAG", "A: called onResume - The Activity is visible and active!")
    }

    override fun onPause(){
        super.onPause()
        Log.d("TAG", "A: called onPause - focusing on another Activity")
    }

    override fun onStop() {
        super.onStop()
        Log.d("TAG", "A: called onStop - The Activity is not visible anymore")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("TAG", "A: called onRestart - Coming back from being 'stopped'")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("TAG", "A: called onDestroy - The Activity is being destroyed")
    }
}