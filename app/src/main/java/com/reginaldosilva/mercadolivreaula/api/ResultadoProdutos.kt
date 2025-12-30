package com.reginaldosilva.mercadolivreaula.api

data class ResultadoProdutos(
    val limit: Int,
    val products: List<Product>,
    val skip: Int,
    val total: Int
)