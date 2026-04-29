package com.gabi.br.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gabi.br.entity.Cliente;

public interface ClienteRepository extends JpaRepository <Cliente, Long> {
	
	List<Cliente> findByNome(String nome);

	// AQUI ELE VAI RETORNAR UMA LISTA DE CLIENTES
}

// RESPONSÁVEL POR ACESSAR O BANCO DE DADOS
// JPA FORNECE METODOS PRONTOS E PERMITE CRIAR CONSULTAS AUTOMATICAS PELO NOME DO METODO