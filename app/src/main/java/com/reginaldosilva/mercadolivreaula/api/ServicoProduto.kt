package com.reginaldosilva.mercadolivreaula.api
import retrofit2.Response
import retrofit2.http.GET

interface ServicoProduto {

    @GET("products")
    suspend fun listarProdutos(): Response<ResultadoProdutos>

}