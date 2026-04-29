package com.gabi.br.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.gabi.br.dto.ClienteRequestDTO;
import com.gabi.br.entity.Cliente;
import com.gabi.br.service.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/clientes") // TODOS OS ENDPOINTS COMEÇAM COM /CLIENTES
public class ClienteController {

	private final ClienteService clienteService;
	// GUARDA O SERVICE

	public ClienteController(ClienteService clienteService) { // CONSTRUTOR, DAQUI SAI O SERVICE
		this.clienteService = clienteService;
	}

	@GetMapping("/{id}") // BUSCA O CLIENTE PELO ID
	public ResponseEntity<Cliente> getCliente(@PathVariable Long id) { // RECEBE O ID DA URL

		Cliente cliente = clienteService.getClienteById(id); // PEDE PRO SERVICE BUSCAR O CLIENTE

		if (cliente != null) {
			return ResponseEntity.ok(cliente); // AQUI ELE RETORNA CLIENTE SE TIVER ADICIONADO UM
		}

		return ResponseEntity.notFound().build();
	}

	@GetMapping
	public List<Cliente> getAllClientes() { // RETORNA TODOS OS CLIENTES CADASTRADOS E PEDE A LISTA
		return clienteService.getAllClientes(); 
	}

	@PostMapping
	public ResponseEntity<Cliente> createCliente(@Valid @RequestBody ClienteRequestDTO dto) {

		Cliente cliente = clienteService.converterParaEntity(dto);
		Cliente clienteSalvo = clienteService.cadastrarCliente(cliente);

		return ResponseEntity.status(HttpStatus.CREATED).body(clienteSalvo);
	}
	
	@PutMapping("/{id}")
    public ResponseEntity<Cliente> update(@PathVariable Long id, @Valid @RequestBody ClienteRequestDTO dto) {
        return ResponseEntity.ok(clienteService.update(id, dto));
    }

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
		clienteService.deleteCliente(id);
		return ResponseEntity.noContent().build();
	}

	@GetMapping("/buscar")
	public List<Cliente> buscarPorNome(@RequestParam String nome) {
		return clienteService.buscarPorNome(nome);
	}
}