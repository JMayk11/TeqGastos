package com.example.teqgastos.network

data class CategoriaDto(
    val id: Int,
    val nombre: String,
    val topeMaximo: Double,
    val descripcionTope: String
)

data class CentroCostoDto(
    val id: Int,
    val etiqueta: String
)

data class MindicadorResponse(
    val uf: IndicadorDetalle?,
    val dolar: IndicadorDetalle?
)

data class IndicadorDetalle(
    val codigo: String,
    val nombre: String,
    val valor: Double
)