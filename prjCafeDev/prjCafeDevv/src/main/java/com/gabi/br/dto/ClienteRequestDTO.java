package com.gabi.br.dto;


// AQUI NO DTO, ELE APENAS PEGA AS INFORMACOES QUE JA TEMOS 
// NA ENTIDADE E COMO É UM REQUEST ELE PEGA TUDO
// ATE O QUE O USUARIO NAO VAI VER

public class ClienteRequestDTO {
	private Long id;
	
	private String nome;
	
	private String email;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
}
