package com.example.nkwar_ipa_raquel_modelod

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.nkwar_ipa_raquel_modelod.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    public val listaMesas = listOf(
        Mesa (1, 11, false),
        Mesa (2, 12, false),
        Mesa (3, 13, true),
        Mesa (4, 14,false),
    )

    public val listaNumerosMesa = listOf(
        getNumeroMesaById(1),
        getNumeroMesaById(2),
        getNumeroMesaById(3),
        getNumeroMesaById(4),
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        configurarSpinner()
        configurarEvento()
    }

    private fun configurarSpinner(){
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listaNumerosMesa)

        adapter.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)

        binding.spMesas.adapter = adapter
    }

    private fun configurarEvento(){
        binding.btnContinuar.setOnClickListener {
            procesarMesaSeleccionada()
        }
    }

    private fun getNumeroMesaById(id: Int): Int? {
        for (mesa in listaMesas){
            if (mesa.id == id){
                return mesa.numMesa
            }
        }

        return null
    }

    fun getMesaByNumero(numero: Int): Mesa? {
        for (mesa in listaMesas){
            if (mesa.numMesa == numero){
                return mesa
            }
        }

        return null
    }

    private fun procesarMesaSeleccionada(){
        val mesaSeleccionada: Int = binding.spMesas.selectedItem as Int
        val objetoMesaSeleccionada = getMesaByNumero(mesaSeleccionada)

        navegarAPantalla(objetoMesaSeleccionada)
    }

    private fun navegarAPantalla(mesa: Mesa?){
        if (mesa?.isOcupada ?: false){
            intent = Intent(this, CobroServicioActivity::class.java)
        } else {
            intent = Intent(this, PedidoActivity::class.java)
        }

        intent.putExtra("EXTRA_MESA_NUMERO", mesa?.numMesa ?: 0)

        startActivity(intent)
    }
}

 public data class Mesa (
    val id: Int,
    val numMesa: Int,
    val isOcupada: Boolean = false
)