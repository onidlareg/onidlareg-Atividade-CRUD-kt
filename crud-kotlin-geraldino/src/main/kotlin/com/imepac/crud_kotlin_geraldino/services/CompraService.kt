package com.imepac.crud_kotlin_geraldino.services

import com.imepac.crud_kotlin_geraldino.dto.CompraDTO
import com.imepac.crud_kotlin_geraldino.entity.Compra
import com.imepac.crud_kotlin_geraldino.entity.StatusPedidoCompra
import com.imepac.crud_kotlin_geraldino.repositories.CompraRepository
import com.imepac.crud_kotlin_geraldino.repositories.PedidoCompraRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class CompraService(
    private val compraRepository: CompraRepository,
    private val pedidoCompraRepository: PedidoCompraRepository
) {


    @Transactional
    fun criar(dto: CompraDTO): Compra {

        val pedidos = pedidoCompraRepository.findAllById(dto.pedidosCompraIds)


        pedidos.forEach { pedidoCompra ->
            pedidoCompra.status = StatusPedidoCompra.APROVADO
        }


        val compra = Compra(
            descricao = dto.descricao,
            pedidosCompra = pedidos
        )


        return compraRepository.save(compra)
    }


    fun listar(): List<Compra> = compraRepository.findAll()

    fun buscar(id: Long): Compra? = compraRepository.findById(id).orElse(null)

    fun deletar(id: Long): Boolean {
        if (!compraRepository.existsById(id)) return false
        compraRepository.deleteById(id)
        return true
    }
}