package com.imepac.crud_kotlin_geraldino.dto

data class ItemAprovadoInfo(
    val pedidoCompraId: Long,
    val usuarioId: Long,
    val fornecedorId: Long,
    val status: String
)