package com.imepac.crud_kotlin_geraldino.entity

import com.fasterxml.jackson.annotation.JsonIgnore // Importe esta anotação
import jakarta.persistence.*

@Entity
data class PedidoCompra(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    @JoinColumn(name = "pedido_id")
    val pedido: Pedido,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fornecedor_id")
    val fornecedor: Fornecedor,

    @Enumerated(EnumType.STRING)
    var status: StatusPedidoCompra = StatusPedidoCompra.PENDENTE,

    var quantidade: Int = 0,

    @ManyToMany(mappedBy = "pedidosCompra")
    @JsonIgnore
    val compras: List<Compra> = listOf()
)