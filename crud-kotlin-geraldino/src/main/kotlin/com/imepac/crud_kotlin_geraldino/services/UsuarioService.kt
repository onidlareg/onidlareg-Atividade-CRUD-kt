package com.imepac.crud_kotlin_geraldino.services

import com.imepac.crud_kotlin_geraldino.entity.Fornecedor
import com.imepac.crud_kotlin_geraldino.entity.Usuario
import com.imepac.crud_kotlin_geraldino.repositories.FornecedorRepository
import com.imepac.crud_kotlin_geraldino.repositories.UsuarioRepository
import org.springframework.stereotype.Service

@Service
class UsuarioService(
    private val usuarioRepository: UsuarioRepository,
    private val fornecedorRepository: FornecedorRepository
) {
    fun listar(): List<Usuario> = usuarioRepository.findAll()

    fun buscar(id: Long): Usuario? = usuarioRepository.findById(id).orElse(null)

    fun criarUsuario(usuario: Usuario): Usuario {
        return usuarioRepository.save(usuario)
    }

    fun atualizarUsuario(id: Long, usuario: Usuario): Usuario? {
        val usuarioExistente = usuarioRepository.findById(id).orElse(null) ?: return null
        val usuarioAtualizado = usuarioExistente.copy(nome = usuario.nome, email = usuario.email)
        return usuarioRepository.save(usuarioAtualizado)
    }

    fun deletar(id: Long) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id)
        }
    }


    fun listarUsuariosDoFornecedor(fornecedorId: Long): List<Usuario> {
        if (!fornecedorRepository.existsById(fornecedorId)) {
            return emptyList()
        }
        return usuarioRepository.findUsuariosByFornecedorId(fornecedorId)
    }
}