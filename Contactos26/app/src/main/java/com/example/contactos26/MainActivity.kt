package com.example.contactos26

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.contactos26.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val contactos : ActivityMainBinding = ActivityMainBinding.inflate(layoutInflater)
        contactos.vistaContactos.layoutManager = LinearLayoutManager(this)
        contactos.vistaContactos.adapter = ContactosAdapter(
            listOf(
                Contacto("Juan","611123456", "juan.correo@gmail.com"),
                Contacto("María", "678456123", "maria.correo@gmail.com"),
                Contacto("Raúl","644789456", "raul.correo@gmail.com"),
                Contacto("Ana","693882147", "ana.correo@gmail.com"),
                Contacto("Paula","617902093", "paula.correo@gmail.com"),
                Contacto("Marcos","678920467", "marcos.correo@gmail.com"),
                Contacto("Nora","678029758", "nora.correo@gmail.com"),
                Contacto("Carlos", "612345678", "carlos.correo@gmail.com"),
                Contacto("Sofía", "689123456", "sofia.correo@gmail.com"),
                Contacto("David", "654987321", "david.correo@gmail.com"),
                Contacto("Lucía", "677112233", "lucia.correo@gmail.com"),
                Contacto("Javier", "633445566", "javier.correo@gmail.com"),
                Contacto("Elena", "699887766", "elena.correo@gmail.com"),
                Contacto("Alejandro", "622334455", "alejandro.correo@gmail.com"),
                Contacto("Carmen", "644556677", "carmen.correo@gmail.com"),
                Contacto("Gonzalo", "688776655", "gonzalo.correo@gmail.com"),
                Contacto("Isabel", "611998877", "isabel.correo@gmail.com"),
                // Añade más
            ),object : ContactoPulsadoListener{
                override fun contactoPulsado(contacto: Contacto) {
                    // Notificación con Snackbar de Material 3 usando la vista contenedora binding.root
                    Snackbar.make(contactos.root, "Iniciando llamada a ${contacto.nombre}...", Snackbar.LENGTH_SHORT).show()

                    val dial = Intent(
                        Intent.ACTION_DIAL,
                        ("tel:" + contacto.tfno).toUri()
                    ) // Creamos una llamada al Intent de llamadas
                    startActivity(dial)
                }

                override fun onBotonInfoPulsado(contacto: Contacto) {
                    val intent = Intent(this@MainActivity, InfoActivity::class.java).apply {
                        putExtra("EXTRA_CONTACTO", contacto)
                    }
                    startActivity(intent)
                }
            }

        )
        setContentView(contactos.root)

    }

}