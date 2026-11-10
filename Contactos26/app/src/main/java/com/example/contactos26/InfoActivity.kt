package com.example.contactos26

import android.R.attr.data
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.net.toUri
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.contactos26.databinding.ActivityInfoBinding
import com.google.android.material.snackbar.Snackbar

class InfoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        lateinit var binding: ActivityInfoBinding
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_info)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding = ActivityInfoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Recuperar el objeto Contacto enviado en el Intent
        val contacto = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                intent.getSerializableExtra("EXTRA_CONTACTO", Contacto::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getSerializableExtra("EXTRA_CONTACTO") as? Contacto
        }
        // Asignar los datos a los TextViews
        contacto?.let { infoContacto ->
            binding.tvNombre.text = infoContacto.nombre
            binding.tvTelefono.text = infoContacto.tfno
            binding.tvCorreo.text = infoContacto.email

            binding.sendEmail.setOnClickListener {
                Snackbar.make(binding.root, "Enviando mensaje...", Snackbar.LENGTH_SHORT).show()
                // Mostrar aviso Toast (Ejercicio 6)
                Toast.makeText(this, "Enviando mensaje...", Toast.LENGTH_SHORT).show()

                // Crear el Intent implícito ACTION_SENDTO con mailto:
                val intentEmail = Intent(Intent.ACTION_SENDTO).apply {
                    data = ("mailto:" + infoContacto.email).toUri()
                }
                startActivity(intentEmail)
            }
            binding.callContact.setOnClickListener {
                // Snackbar pasando la vista raíz (binding.root)
                Snackbar.make(binding.root, "Iniciando llamada...", Snackbar.LENGTH_SHORT).show()

                val intentLlamada = Intent(Intent.ACTION_DIAL, ("tel:" + infoContacto.tfno).toUri())
                startActivity(intentLlamada)
            }
        }
    }
}