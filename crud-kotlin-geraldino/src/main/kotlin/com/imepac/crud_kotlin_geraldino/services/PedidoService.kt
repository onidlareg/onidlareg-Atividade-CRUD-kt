package com.imepac.crud_kotlin_geraldino.services

import com.imepac.crud_kotlin_geraldino.entity.Pedido
import com.imepac.crud_kotlin_geraldino.repositories.PedidoRepository
import com.imepac.crud_kotlin_geraldino.repositories.UsuarioRepository
import org.springframework.stereotype.Service
import java.util.Optional

@Service
class PedidoService(
    private val pedidoRepository: PedidoRepository,
    private val usuarioRepository: UsuarioRepository
) {

    fun salvarPedido(pedido: Pedido): Pedido {
        pedido.calcularValorTotal()
        return pedidoRepository.save(pedido)
    }

    fun buscarPedidoPorid(id: Long): Optional<Pedido> {
        return pedidoRepository.findById(id)
    }

    fun deletarPedido(id: Long) {
        if (pedidoRepository.existsById(id)) {
            pedidoRepository.deleteById(id)
        }
    }

    fun listarPedidos(): List<Pedido> {
        return pedidoRepository.findAll()
    }
}