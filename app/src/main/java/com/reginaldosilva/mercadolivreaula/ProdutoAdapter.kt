package com.reginaldosilva.mercadolivreaula

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.reginaldosilva.mercadolivreaula.api.Product
import com.reginaldosilva.mercadolivreaula.databinding.RvItemProdutoBinding

class ProdutoAdapter(
//    val funcaoClique: () -> Unit
    val funcaoClique: (Product) -> Unit
) : RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder>() {

    private var listaProdutos = listOf<Product>()

    fun configurarLista(lista: List<Product> ){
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
        holder.binding.textTitulo.text = produto.title
        holder.binding.textPreco.text = produto.price.toString()

        Glide.with(holder.binding.root)
            .load(produto.thumbnail)
            .into(holder.binding.imageProduto)


        holder.binding.clProduto.setOnClickListener {
            funcaoClique(produto)
        }
    }

    override fun getItemCount(): Int {
        return listaProdutos.size
    }

    inner class ProdutoViewHolder(val binding: RvItemProdutoBinding)
        : RecyclerView.ViewHolder(binding.root)

}