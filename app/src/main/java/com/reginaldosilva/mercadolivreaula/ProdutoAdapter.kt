package com.reginaldosilva.mercadolivreaula

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.reginaldosilva.mercadolivreaula.databinding.RvItemProdutoBinding

class ProdutoAdapter : RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder>() {

    private lateinit var listaProdutos: List<Produto>

    fun configurarLista(lista: List<Produto> ){
        listaProdutos = lista
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProdutoViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding = RvItemProdutoBinding.inflate(layoutInflater,parent,false)
        return ProdutoViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ProdutoViewHolder,
        position: Int
    ) {
        val produto = listaProdutos[position]
        holder.binding.textTitulo.text = produto.nome
        holder.binding.textPreco.text = produto.preco.toString()
        holder.binding.imageProduto.setImageResource(produto.imagem)
    }

    override fun getItemCount(): Int {
        return listaProdutos.size
    }

    inner class ProdutoViewHolder(val binding: RvItemProdutoBinding)
        : RecyclerView.ViewHolder(binding.root)

}