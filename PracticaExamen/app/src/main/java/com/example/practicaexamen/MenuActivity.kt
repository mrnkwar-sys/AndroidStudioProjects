package com.example.practicaexamen

import android.annotation.SuppressLint
import android.app.Notification.EXTRA_TEXT
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.practicaexamen.databinding.ActivityMenuBinding
import java.net.URI

class MenuActivity : AppCompatActivity() {
    //lateinit permite crear una variable no nula sin asignarle un valor inicial; solo funciona con var
    //binding se crea fuera del contructor porque el layout todavia no se ha inflado
    private lateinit var binding: ActivityMenuBinding

    companion object {
        private const val CAMERA_REQUEST_CODE = 1001
    }

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //Se inicializa aqui porque es cuando es posible inflar el layout, es decir,
        //leer el XML y crear los objetos View correspondientes en memoria
        binding = ActivityMenuBinding.inflate(layoutInflater)

        //binding.root es una referencia directa a la vista raiz del layout XML inflado (el ConstraintLayout)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setUpUi()
        setUpListeners()
    }

    //Coloca el nombre del usuario en la vista
    private fun setUpUi(){
        val userName = intent.getStringExtra(MainActivity.EXTRA_USER)
        binding.greetingText.text = "Welcome, $userName!"
    }

    private fun setUpListeners(){
        binding.systemDialogButton.setOnClickListener { requestCameraPermission() }
        binding.browserButton.setOnClickListener { openBrowser() }
        binding.phoneButton.setOnClickListener { openDialer() }
        binding.messageButton.setOnClickListener { sendSms() }
        binding.shareButton.setOnClickListener { shareText() }
        binding.goBackButton.setOnClickListener { finish() }
    }

    //Devuelve el texto introducido por el usuario
    private fun getSearchInputText(): String {
        return binding.searchInput.text.toString().trim()
    }

    //Abre el dialogo del sistema para que el usuario permita o no utilizar la camara
    private fun requestCameraPermission(){
        //requestPermission muestra el dialogo del sistema preguntando al usuario si permite o deniega el permiso
        //arrayOf(...) es el array de permisos a solicitar, en este caso, solo la camara
        //requestCode es un numero arbitrario que eliges tu para identificar esta solicitud concreta
        //Para que funcione, se deben anadir unas lineas a AndroidManifest.xml
        requestPermissions(arrayOf(android.Manifest.permission.CAMERA), CAMERA_REQUEST_CODE)
    }

    //Abre el navegador y muestra los resultados de la busqueda del usuario
    private fun openBrowser(){
        val query = getSearchInputText()

        if (query.isNotEmpty()){
            //Intent.ACTION_VIEW es una accion implicita que le dice al sistema "quiero ver este contenido"
            //No se especifica que app/Activity se abre, Android decide por ti
            val intent = Intent(Intent.ACTION_VIEW).apply {
                //intent.data indica que es lo que se quiere ver; en este caso, la URl
                data = Uri.parse("https://www.google.com/search?q=$query")
            }
            startActivity(intent)
        }
    }

    //Abre la app del telefono con el numero introducido por el usuario ya marcado
    private fun openDialer(){
        val phoneNumber = getSearchInputText()

        if (phoneNumber.isNotEmpty()){
            //Intent.ACTION_DIAL (implicito) abre el marcador con el numero visible para que el usuario solo pulse llamar
            //Intent.ACTION_CALL permitiria llamar directamente
            //.apply es el equivalente a escribir intent.data, pero sin tener que volver a escribir intent
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phoneNumber")
            }
            startActivity(intent)
        }
    }

    //Abre la aplicacion de mensaje con el texto de prueba al numero introducido por el usuario
    private fun sendSms(){
        val phoneNumber = getSearchInputText()

        if (phoneNumber.isNotEmpty()){
            val intentSms = Intent(Intent.ACTION_VIEW).apply {
                data = Uri.parse("smsto:$phoneNumber")
                putExtra("sms_body", "Hello from my app :)")
            }
            startActivity(intentSms)
        }
    }

    //Permite al usuario elegir por que aplicacion quiere compartir el texto introducido
    private fun shareText(){
        val textToShare = getSearchInputText()

        if (textToShare.isNotEmpty()){
            //Intent.ACTION_SEND es una accion implicita que le dice al sistema "quiero compartir esto"
            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"

                //Intent.EXTRA_TEXT define el formato esperado del dato que se adjunta
                putExtra(Intent.EXTRA_TEXT, textToShare)
            }
            //Intent.createChooser permite al usuario elegir entre varias apps en lugar de abrir siempre la misma por defecto
            startActivity(Intent.createChooser(shareIntent, "Share with..."))
        }
    }
}