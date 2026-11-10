package com.example.contactos26

import android.media.Image
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ContactosAdapter(private val contactos: List<Contacto>, private val contactoPulsadoListener:ContactoPulsadoListener):RecyclerView.Adapter<ContactosAdapter.ViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_contacto, parent, false)

        return ViewHolder(itemView)

    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val contacto = contactos[position]
        holder.nombreView.text = contacto.nombre
        holder.tfnoView.text = contacto.tfno
        holder.btnInfo.setOnClickListener{
            contactoPulsadoListener.contactoPulsado(contacto)
        }
        holder.btnInfo.setOnClickListener {
            contactoPulsadoListener.onBotonInfoPulsado(contacto)
        }

        val ultimoNum = holder.tfnoView.text.last()

        when(ultimoNum){
            '0' -> holder.imageView.setImageResource(R.drawable.number00)
            '1' -> holder.imageView.setImageResource(R.drawable.number01)
            '2' -> holder.imageView.setImageResource(R.drawable.number02)
            '3' -> holder.imageView.setImageResource(R.drawable.number03)
            '4' -> holder.imageView.setImageResource(R.drawable.number04)
            '5' -> holder.imageView.setImageResource(R.drawable.number05)
            '6' -> holder.imageView.setImageResource(R.drawable.number06)
            '7' -> holder.imageView.setImageResource(R.drawable.number07)
            '8' -> holder.imageView.setImageResource(R.drawable.number08)
            '9' -> holder.imageView.setImageResource(R.drawable.number09)
        }


    }

    override fun getItemCount(): Int {
        return contactos.size
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val imageView: ImageView = itemView.findViewById(R.id.imageView)
            val nombreView: TextView = itemView.findViewById(R.id.tvNombre)
            val tfnoView: TextView = itemView.findViewById(R.id.tvTelefono)
            val btnInfo: Button = itemView.findViewById(R.id.btnInfo)
        }
    }