package com.imepac.crud_kotlin_geraldino.controller

import com.imepac.crud_kotlin_geraldino.dto.CompraDTO
import com.imepac.crud_kotlin_geraldino.entity.Compra
import com.imepac.crud_kotlin_geraldino.services.CompraService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/compras")
class CompraController(private val service: CompraService) {


    @PostMapping
    fun criar(@RequestBody dto: CompraDTO): ResponseEntity<Compra> {
        val compraCriadaEAprovada = service.criar(dto)
        return ResponseEntity.status(HttpStatus.CREATED).body(compraCriadaEAprovada)
    }

    @GetMapping("/{id}")
    fun buscar(@PathVariable id: Long): ResponseEntity<Compra> {
        val compra = service.buscar(id)
        return if (compra != null) {
            ResponseEntity.ok(compra)
        } else {
            ResponseEntity.notFound().build()
        }
    }

    @GetMapping
    fun listar(): List<Compra> = service.listar()

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        return if (service.deletar(id)) ResponseEntity.noContent().build()
        else ResponseEntity.notFound().build()
    }
}