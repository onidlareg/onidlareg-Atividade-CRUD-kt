package com.imepac.crud_kotlin_geraldino.dto

data class CompraResponseDTO(
    val id: Long,
    val descricao: String,
    val itens: List<ItemAprovadoInfo>
)