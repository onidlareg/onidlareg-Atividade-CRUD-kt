package com.imepac.crud_kotlin_geraldino.dto

data class CompraDTO(
    val descricao: String,
    val pedidosCompraIds: List<Long>
)