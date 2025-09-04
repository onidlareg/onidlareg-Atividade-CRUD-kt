package com.imepac.crud_kotlin_geraldino.controller

import com.imepac.crud_kotlin_geraldino.dto.PedidoCompraDTO
import com.imepac.crud_kotlin_geraldino.entity.PedidoCompra
import com.imepac.crud_kotlin_geraldino.services.PedidoCompraService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/pedidoCompras")
class PedidoCompraController(private val service: PedidoCompraService) {

    @PostMapping
    fun criar(@RequestBody dto: PedidoCompraDTO): ResponseEntity<PedidoCompra> {
        val criado = service.criar(dto)
        return ResponseEntity.status(HttpStatus.CREATED).body(criado)
    }

    @GetMapping
    fun listar(): List<PedidoCompra> = service.listar()

    @GetMapping("/{id}")
    fun buscar(@PathVariable id: Long): ResponseEntity<PedidoCompra> {
        return service.buscar(id)?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()
    }

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: Long, @RequestBody pedidoCompra: PedidoCompra): ResponseEntity<PedidoCompra> {
        return service.atualizar(id, pedidoCompra)?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()
    }

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        return if (service.deletar(id)) ResponseEntity.noContent().build()
        else ResponseEntity.notFound().build()
    }
}