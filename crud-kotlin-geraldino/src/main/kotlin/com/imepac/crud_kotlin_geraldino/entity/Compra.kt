package com.imepac.crud_kotlin_geraldino.entity

import jakarta.persistence.*

@Entity
data class Compra(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var descricao: String,

    @ManyToMany
    @JoinTable(name = "compra_pedidos_compra")
    val pedidosCompra: List<PedidoCompra> = listOf()
)