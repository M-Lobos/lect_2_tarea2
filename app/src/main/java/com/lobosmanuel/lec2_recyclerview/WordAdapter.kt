package com.lobosmanuel.lec2_recyclerview

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.helper.widget.Carousel
import androidx.recyclerview.widget.RecyclerView
import com.lobosmanuel.lec2_recyclerview.databinding.WordItemListBinding

/*4 Extending class WORDADATER de Recyclerview.Adapter
contains the inner class WORDVIEWHOLER */

//Representation of data
class WordAdapter
    (private val wordList: MutableList<String>,
            private val listener : (String, Int) -> Unit // sends word + position
            ): RecyclerView.Adapter<WordAdapter.WordViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WordViewHolder {

        val mBinding = WordItemListBinding.inflate(LayoutInflater.from(parent.getContext()),
            parent, false)
        return WordViewHolder(mBinding)

    }

    // paso 7 ESTE  MÉTODO DIBUJA LAS VISTAS
    // VA POSICIONANDO CADA ELEMENTO DEL RV
    override fun onBindViewHolder(holder: WordViewHolder, position: Int
    ) {

        //val elemento =mwordList.get(position)
        // holder.textView.setText(elemento)

        val element = wordList[position]
        holder.textView.text = element

        // el rv se puede haccer un click y capta la palabra y la posicion
        holder.itemView.setOnClickListener {
            // Log antes de llamar al listener
            Log.d("WordAdapter", "Item clicked: word=$element, position=$position")
            listener(element,position)

        }


    }

    override fun getItemCount(): Int {

        return wordList.size
    }


    /*****************1. Paso Crear clase interna que se llama ViewHolder */
    // INICIALIZAMOs TEXVIEW QUE ES DENTRO DEL XML  Y LLAMAMOS MBINDING QUE ES DE LA CLASE XML QUE CONTIENE TEXVIEW
    // NOS PEDIRA IMPLEMENTAR SU CONSTRUCTOR DE LA SUPER CLASE
    // CAMBIAMOS EL ELEMENTO ANTERIOR Y REFERENCIAMOS A LA CLASE BINDING QUE REPRESENTA NUESTRO LAYOUT WORD ITEM LIST


    inner class WordViewHolder(mBinding: WordItemListBinding) :
        RecyclerView.ViewHolder(mBinding.getRoot()) {

        val textView: TextView

        init {

            textView = mBinding.textView
        }
    }



}