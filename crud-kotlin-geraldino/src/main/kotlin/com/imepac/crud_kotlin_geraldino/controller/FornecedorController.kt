package com.imepac.crud_kotlin_geraldino.controller

import com.imepac.crud_kotlin_geraldino.entity.Fornecedor
import com.imepac.crud_kotlin_geraldino.entity.Usuario
import com.imepac.crud_kotlin_geraldino.services.FornecedorService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/fornecedores")
class FornecedorController(private val service: FornecedorService) {

    @GetMapping
    fun listar(): List<Fornecedor> = service.listar()

    @GetMapping("/{id}")
    fun buscar(@PathVariable id: Long): ResponseEntity<Fornecedor> = service.buscar(id)
        ?.let { ResponseEntity.ok(it) }
        ?: ResponseEntity.notFound().build()

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun criar(@RequestBody fornecedor: Fornecedor): Fornecedor = service.criarFornecedor(fornecedor)

    @PutMapping("/{id}")
    fun atualizar(@PathVariable id: Long, @RequestBody fornecedor: Fornecedor): ResponseEntity<Fornecedor> =
        service.atualizarFornecedor(id, fornecedor)
            ?.let { ResponseEntity.ok(it) }
            ?: ResponseEntity.notFound().build()

    @DeleteMapping("/{id}")
    fun deletar(@PathVariable id: Long): ResponseEntity<Void> {
        service.deletar(id)
        return ResponseEntity.noContent().build()
    }

    @GetMapping("/{id}/usuarios")
    fun listarUsuariosDoFornecedor(@PathVariable id: Long): ResponseEntity<List<Usuario>> {
        val usuarios = service.listarUsuariosDoFornecedor(id)
        return ResponseEntity.ok(usuarios)
    }
}
