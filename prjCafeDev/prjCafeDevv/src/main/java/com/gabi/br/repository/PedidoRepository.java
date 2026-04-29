package com.gabi.br.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gabi.br.entity.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

	List<Pedido> findByClienteNome(String nome);
}