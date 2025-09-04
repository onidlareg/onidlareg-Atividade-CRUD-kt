package com.imepac.crud_kotlin_geraldino.repositories

import com.imepac.crud_kotlin_geraldino.entity.PedidoCompra
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface PedidoCompraRepository : JpaRepository<PedidoCompra, Long>
