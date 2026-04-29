package com.gabi.br.dto;

import java.time.LocalDate;

public class PedidoResponseDTO {

    private Long id;
    private String descricao;
    private Double valorTotal;
    private LocalDate dataPedido;
    private String clienteNome;
    private String clienteEmail;

    public PedidoResponseDTO(Long id, String descricao, Double valorTotal, LocalDate dataPedido, String clienteNome, String clienteEmail) {
        this.id = id;
        this.descricao = descricao;
        this.valorTotal = valorTotal;
        this.dataPedido = dataPedido;
        this.clienteNome = clienteNome;
        this.clienteEmail = clienteEmail;
    }

    public Long getId() {
        return id;
    }

    public String getDescricao() {
        return descricao;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public String getClienteEmail() {
        return clienteEmail;
    }
}