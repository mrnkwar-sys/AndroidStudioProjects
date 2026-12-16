package com.example.nkwar_ipa_raquel_modelod

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.appcompat.app.AppCompatActivity
import com.example.nkwar_ipa_raquel_modelod.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    public val listaMesas = mutableListOf(
        Mesa (1, 1, 0, "Café", 0.00, false),
        Mesa (2, 2, 3, "Café y Tostada", 7.5,true),
        Mesa (3, 3, 1, "Tostada", 1.0,true),
        Mesa (4, 4, 0, "Café", 0.0,false),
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
        configurarEventoBtn01()
        configurarEventoBtn02()
        configurarEventoBtn03()
        configurarEventoBtn04()
    }

    private fun configurarSpinner(){
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listaNumerosMesa)

        adapter.setDropDownViewResource(androidx.appcompat.R.layout.support_simple_spinner_dropdown_item)

        binding.spMesas.adapter = adapter
    }

    private fun configurarEventoBtn01(){
        binding.btnMesa01.setOnClickListener {
            procesarMesaSeleccionada(1)
        }
    }

    private fun configurarEventoBtn02(){
        binding.btnMesa02.setOnClickListener {
            procesarMesaSeleccionada(2)
        }
    }

    private fun configurarEventoBtn03(){
        binding.btnMesa03.setOnClickListener {
            procesarMesaSeleccionada(3)
        }
    }

    private fun configurarEventoBtn04(){
        binding.btnMesa04.setOnClickListener {
            procesarMesaSeleccionada(4)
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

//    private fun getMesaById(id: Int): Mesa? {
//        for (mesa in listaMesas){
//            if (mesa.id == id){
//                return mesa
//            }
//        }
//        return null
//    }

    private fun procesarMesaSeleccionada(id: Int){
        val mesaSeleccionada: Int = id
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
    val numComensales: Int,
    val pedido: String,
    val importeTotal: Double,
    val isOcupada: Boolean = false
)