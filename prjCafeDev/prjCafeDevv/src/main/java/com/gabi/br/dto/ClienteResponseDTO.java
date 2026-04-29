package com.gabi.br.dto;

// JA NO RESPONSE, É APENAS A RESPOSTA,
// O USUARIO POR EXEMPLO NÃO VAI PRECISAR FALAR O ID
// ENTAO NAO ADICIONAMOS ELE AQUI :)

public class ClienteResponseDTO {
	private String nome;
	private String email;
	
	public ClienteResponseDTO(String nome, String email) {
		super();
		this.nome = nome;
		this.email = email;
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
