package com.reginaldosilva.mercadolivreaula

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.reginaldosilva.mercadolivreaula.api.Product
import com.reginaldosilva.mercadolivreaula.api.ServicoProduto
import com.reginaldosilva.mercadolivreaula.databinding.ActivityMainBinding
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityMainBinding.inflate(layoutInflater)
    }

    private val retrofit by lazy {
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private lateinit var produtoAdapter: ProdutoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        inicilizarRecyclerView()
    }

    private fun inicilizarRecyclerView() {


        produtoAdapter = ProdutoAdapter{ produto ->
            val intent = Intent(this, DetalhesActivity::class.java)
            intent.putExtra("titulo", produto.title)
            intent.putExtra("preco", produto.price.toString())
            intent.putExtra("thumb", produto.thumbnail)
            intent.putExtra("descricao", produto.description)
            startActivity(intent)
        }

        val servicoProduto = retrofit.create(ServicoProduto::class.java)
        lifecycleScope.launch {
            try {

                val resposta = servicoProduto.listarProdutos()
                val listaProdutos = resposta.body()?.products
                if(listaProdutos != null){
                    produtoAdapter.configurarLista(listaProdutos)
                }
            }catch (e: Exception){
            }
        }

        binding.rvProdutos.adapter = produtoAdapter
        binding.rvProdutos.layoutManager = LinearLayoutManager(this)
    }
}