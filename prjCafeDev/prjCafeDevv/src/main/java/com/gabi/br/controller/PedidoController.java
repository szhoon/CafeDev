package com.gabi.br.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.gabi.br.dto.PedidoRequestDTO;
import com.gabi.br.entity.Pedido;
import com.gabi.br.service.PedidoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

	private final PedidoService pedidoService;

	public PedidoController(PedidoService pedidoService) {
		this.pedidoService = pedidoService;
	}

	@GetMapping
	public List<Pedido> getAll() {
		return pedidoService.getAll();
	}

	@PostMapping
	public ResponseEntity<Pedido> criar(@Valid @RequestBody PedidoRequestDTO dto) {
		return ResponseEntity.ok(pedidoService.salvar(dto)); // RETORNA OK COM O PEDIDO CRIADO
	}

	@GetMapping("/buscar")
	public List<Pedido> buscarPorNome(@RequestParam String nome) {
		return pedidoService.buscarPorNomeCliente(nome); // PEDE AO SERVICE A BUSCA
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Pedido> getById(@PathVariable Long id) {
	    Pedido pedido = pedidoService.getById(id); // BUSCA PEDIDO NO SERVICE

	    if (pedido != null) {
	        return ResponseEntity.ok(pedido);
	    }

	    return ResponseEntity.notFound().build();
	}
	
	@PutMapping("/{id}")
    public ResponseEntity<Pedido> update(@PathVariable Long id, @Valid @RequestBody PedidoRequestDTO dto) {
        return ResponseEntity.ok(pedidoService.update(id, dto));
    }
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
	    pedidoService.delete(id);
	    return ResponseEntity.noContent().build();
	}
}