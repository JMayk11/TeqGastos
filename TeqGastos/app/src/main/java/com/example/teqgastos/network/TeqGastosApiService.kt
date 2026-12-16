package com.example.teqgastos.network

import com.example.teqgastos.domain.Gasto
import com.example.teqgastos.domain.Usuario
import retrofit2.Response
import retrofit2.http.*

interface TeqGastosApiService {
    @GET("catalogos/categorias")
    suspend fun obtenerCategorias(): List<CategoriaDto>

    @GET("catalogos/centros-costo")
    suspend fun obtenerCentrosCosto(): List<CentroCostoDto>

    @GET("catalogos/roles")
    suspend fun obtenerRoles(): List<String>

    @POST("usuarios/login")
    suspend fun login(@Body credenciales: Map<String, String>): Response<Usuario>

    @POST("usuarios/registro")
    suspend fun registrarUsuario(@Body usuario: Usuario): Response<Usuario>

    @GET("gastos")
    suspend fun obtenerGastos(): List<Gasto>

    @POST("gastos")
    suspend fun crearGasto(@Body gasto: Gasto): Gasto

    @PUT("gastos/{id}/estado")
    suspend fun actualizarEstado(@Path("id") id: Int, @Body body: Map<String, String>): Gasto
}

interface MindicadorApiService {
    @GET("api")
    suspend fun obtenerIndicadores(): MindicadorResponse
}