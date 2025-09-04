package com.imepac.crud_kotlin_geraldino.controller

import com.imepac.crud_kotlin_geraldino.dto.PedidoDTO
import com.imepac.crud_kotlin_geraldino.entity.Pedido
import com.imepac.crud_kotlin_geraldino.repositories.UsuarioRepository
import com.imepac.crud_kotlin_geraldino.services.PedidoService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/pedidos")
class PedidoController(
    private val service: PedidoService,
    private val usuarioRepository: UsuarioRepository
    // FornecedorRepository foi removido daqui
) {

    @PostMapping
    fun criarPedido(@RequestBody dto: PedidoDTO): ResponseEntity<Any> {

        val usuario = usuarioRepository.findById(dto.usuarioId)
            .orElse(null) ?: return ResponseEntity.badRequest().body("Usuário com ID ${dto.usuarioId} não encontrado.")


        val pedido = Pedido(
            valorCompra = dto.valorCompra,
            valorDesconto = dto.valorDesconto,
            usuario = usuario
        )


        val novoPedido = service.salvarPedido(pedido)
        return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido)
    }


    @GetMapping
    fun listarPedidos(): ResponseEntity<List<Pedido>> {
        val pedidos = service.listarPedidos()
        return ResponseEntity(pedidos, HttpStatus.OK)
    }

    @DeleteMapping("/{id}")
    fun deletarPedido(@PathVariable id: Long): ResponseEntity<Void> {
        return if (service.buscarPedidoPorid(id).isPresent) {
            service.deletarPedido(id)
            ResponseEntity(HttpStatus.NO_CONTENT)
        } else {
            ResponseEntity(HttpStatus.NOT_FOUND)
        }
    }
}