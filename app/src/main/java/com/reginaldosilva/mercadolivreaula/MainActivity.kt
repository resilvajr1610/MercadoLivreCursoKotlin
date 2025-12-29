package com.reginaldosilva.mercadolivreaula

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.reginaldosilva.mercadolivreaula.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        inicilizarRecyclerView()
    }

    private fun inicilizarRecyclerView() {

        var listaProdutos = listOf(
            Produto(
                nome = "Notebook", preco = 1900.0, imagem = R.drawable.p1
            ),
            Produto(
                nome = "Iphone", preco = 2900.0, imagem = R.drawable.p2
            ),
            Produto(
                nome = "PlayStation", preco = 4900.0, imagem = R.drawable.p3
            ),
        )

        var produtoAdapter = ProdutoAdapter()
        produtoAdapter.configurarLista(listaProdutos)
        binding.rvProdutos.adapter = produtoAdapter
        binding.rvProdutos.layoutManager = LinearLayoutManager(this)
    }
}