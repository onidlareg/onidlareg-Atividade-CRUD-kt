package com.imepac.crud_kotlin_geraldino.dto

import com.imepac.crud_kotlin_geraldino.entity.StatusPedidoCompra

data class PedidoCompraDTO(
    val pedidoId: Long,
    val fornecedorId: Long,
    val quantidade: Int
)