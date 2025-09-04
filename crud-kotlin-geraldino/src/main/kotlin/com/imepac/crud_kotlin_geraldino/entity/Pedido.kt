package com.imepac.crud_kotlin_geraldino.entity

import jakarta.persistence.*

@Entity
data class Pedido(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    val usuario: Usuario,

    var valorCompra: Double = 0.0,
    var valorDesconto: Double = 0.0,
    var valorTotal: Double = 0.0
) {
    fun calcularValorTotal() {
        this.valorTotal = valorCompra - valorDesconto
    }
}