package com.example.apptelascomlista.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.apptelascomlista.model.Produto
import com.example.apptelascomlista.R


class ProdutoAdapter(private val produtos: List<Produto>): RecyclerView.Adapter<ProdutoAdapter.ViewHolder>()
{

    class ViewHolder(view: View): RecyclerView.ViewHolder(view){
        val img: ImageView = view.findViewById(R.id.Img_produto)
        val nome: TextView = view.findViewById(R.id.txv_nome_produto)
        val preco: TextView = view.findViewById(R.id.txv_valor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_produto,parent,false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val produto = produtos[position]
        holder.nome.text = produto.nome
        holder.preco.text = produto.preco
        holder.img.setImageResource(produto.imagem)
    }

    override fun getItemCount() = produtos.size

}