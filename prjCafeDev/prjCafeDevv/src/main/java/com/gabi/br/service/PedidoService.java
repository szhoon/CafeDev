package com.gabi.br.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.gabi.br.dto.PedidoRequestDTO;
import com.gabi.br.entity.Cliente;
import com.gabi.br.entity.Pedido;
import com.gabi.br.repository.ClienteRepository;
import com.gabi.br.repository.PedidoRepository;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;

    public PedidoService(PedidoRepository pedidoRepository, ClienteRepository clienteRepository) {
        this.pedidoRepository = pedidoRepository;
        this.clienteRepository = clienteRepository;
    }

    public List<Pedido> getAll() {
        return pedidoRepository.findAll();
    }

    public Pedido salvar(PedidoRequestDTO dto) {

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("o cliente não encontrado"));

        Pedido pedido = new Pedido();
        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setDataPedido(LocalDate.now());
        pedido.setCliente(cliente);

        return pedidoRepository.save(pedido);
    }

    public List<Pedido> buscarPorNomeCliente(String nome) {
        return pedidoRepository.findByClienteNome(nome);
    }
    
    public Pedido getById(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }
    
    public void delete(Long id) {
        pedidoRepository.deleteById(id);
    }
    
    public Pedido update(Long id, PedidoRequestDTO dto) {

        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));

        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        pedido.setDescricao(dto.getDescricao());
        pedido.setValorTotal(dto.getValorTotal());
        pedido.setCliente(cliente);

        return pedidoRepository.save(pedido);
    }
}