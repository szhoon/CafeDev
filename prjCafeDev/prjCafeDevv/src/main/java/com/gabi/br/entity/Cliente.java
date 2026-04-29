package com.gabi.br.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;

@Entity
@Table(name="tb_cliente") // AQUI É NOSSA TABELA QUE VAI PRO MY SQL
public class Cliente {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) // ISSO AQUI SERVE PRO ID SEMPRE SER GERADO PELO BANCO DE DADOS 
	private Long id;
	private String nome;
	
	@Email
	private String email;
	
	public Cliente() {
		
	} 
	// ELE É UM CONSTRUTOR SEM PARAMETROS, É USADO PRA PERMITIR QUE O OBJETO SEJA CRIADO AUTOMATICAMENTE
	// USA QUANDO SE TEM JPA
	
	public Cliente(Long id, String nome, @Email String email) {
		this.id = id;
		this.nome = nome;
		this.email = email;
	}
	// ESSE É O CONSTRUTOR COM PARAMETROS, ELE JA VEM COM AS COISAS ESCRITAS AUTOMATICAMENTE
	// NESSE CASO SIGNIFICA QUE QUANDO CRIAR UM CLIENTE, JÁ VAI VIR NOME E EMAIL
	
	
	

	public Long getId() {
		return id;
	}
	
	// GET = PEGAR
	// AQUI ELE PEGA O ID QUE FOI GERADO

	public void setId(Long id) {
		this.id = id;
	}
	
	// SET = COLOCAR
	// AQUI ELE MANDA O ID

	public String getNome() {
		return nome;
	}
	// ME MOSTRE O NOME

	public void setNome(String nome) {
		this.nome = nome;
	}
	// DEFINE O NOME

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

}
