package com.imepac.crud_kotlin_geraldino.services

import com.imepac.crud_kotlin_geraldino.entity.Fornecedor
import com.imepac.crud_kotlin_geraldino.entity.Usuario
import com.imepac.crud_kotlin_geraldino.repositories.FornecedorRepository
import com.imepac.crud_kotlin_geraldino.repositories.UsuarioRepository
import org.springframework.stereotype.Service

@Service
class FornecedorService(
    private val fornecedorRepository: FornecedorRepository,
    private val usuarioRepository: UsuarioRepository
) {

    fun listar(): List<Fornecedor> = fornecedorRepository.findAll()

    fun buscar(id: Long): Fornecedor? = fornecedorRepository.findById(id).orElse(null)

    fun criarFornecedor(fornecedor: Fornecedor): Fornecedor {
        return fornecedorRepository.save(fornecedor)
    }

    fun atualizarFornecedor(id: Long, fornecedor: Fornecedor): Fornecedor? {
        val existente = fornecedorRepository.findById(id).orElse(null) ?: return null
        val atualizado = existente.copy(
            nome = fornecedor.nome,
            cnpj = fornecedor.cnpj
        )
        return fornecedorRepository.save(atualizado)
    }

    fun deletar(id: Long): Boolean {
        fornecedorRepository.deleteById(id)
        return true
    }

    fun listarUsuariosDoFornecedor(fornecedorId: Long): List<Usuario> {
        if (!fornecedorRepository.existsById(fornecedorId)) {
            return emptyList()
        }
        return usuarioRepository.findUsuariosByFornecedorId(fornecedorId)
    }
}
