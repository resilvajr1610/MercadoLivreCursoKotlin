package com.reginaldosilva.mercadolivreaula

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.reginaldosilva.mercadolivreaula.databinding.ActivityDetalhesBinding
import com.reginaldosilva.mercadolivreaula.databinding.ActivityMainBinding

class DetalhesActivity : AppCompatActivity() {

    private val binding by lazy {
        ActivityDetalhesBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        setSupportActionBar(binding.tbDetalhes)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Detalhes"

        val extra = intent.extras
        if (extra != null) {
            val titulo = extra.getString("titulo")
            val preco = extra.getString("preco")
            val descricao = extra.getString("descricao")
            val thumb = extra.getString("thumb")

            binding.textDetalheTitulo.text = titulo
            binding.textDetalhePreco.text = preco
            binding.textDetalheDescricao.text = descricao
            Glide.with(this)
                .load(thumb)
                .into(binding.imageDetalheProduto)

        }
    }
}