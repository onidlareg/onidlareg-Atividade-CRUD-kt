package com.imepac.crud_kotlin_geraldino.services

import com.imepac.crud_kotlin_geraldino.dto.PedidoCompraDTO
import com.imepac.crud_kotlin_geraldino.entity.PedidoCompra
import com.imepac.crud_kotlin_geraldino.repositories.FornecedorRepository // Importe
import com.imepac.crud_kotlin_geraldino.repositories.PedidoCompraRepository
import com.imepac.crud_kotlin_geraldino.repositories.PedidoRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class PedidoCompraService(
    private val repository: PedidoCompraRepository,
    private val pedidoRepository: PedidoRepository,
    private val fornecedorRepository: FornecedorRepository // Repositório adicionado
) {

    @Transactional
    fun criar(dto: PedidoCompraDTO): PedidoCompra {

        val pedido = pedidoRepository.findById(dto.pedidoId)
            .orElseThrow { RuntimeException("Pedido com ID ${dto.pedidoId} não encontrado.") }


        val fornecedor = fornecedorRepository.findById(dto.fornecedorId)
            .orElseThrow { RuntimeException("Fornecedor com ID ${dto.fornecedorId} não encontrado.") }


        val novoPedidoCompra = PedidoCompra(
            quantidade = dto.quantidade,
            pedido = pedido,
            fornecedor = fornecedor
        )
        return repository.save(novoPedidoCompra)
    }


    fun listar(): List<PedidoCompra> {
        return repository.findAll()
    }

    fun buscar(id: Long): PedidoCompra? {
        return repository.findById(id).orElse(null)
    }

    fun atualizar(id: Long, novo: PedidoCompra): PedidoCompra? {
        val existente = repository.findById(id).orElse(null) ?: return null

        val atualizado = existente.copy(
            quantidade = novo.quantidade,
            status = novo.status,
            pedido = novo.pedido,
            fornecedor = novo.fornecedor
        )

        return repository.save(atualizado)
    }

    fun deletar(id: Long): Boolean {
        if (!repository.existsById(id)) return false
        repository.deleteById(id)
        return true
    }
}