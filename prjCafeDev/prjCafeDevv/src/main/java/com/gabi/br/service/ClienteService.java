package com.gabi.br.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.gabi.br.dto.ClienteRequestDTO;
import com.gabi.br.entity.Cliente;
import com.gabi.br.repository.ClienteRepository;

@Service
public class ClienteService {
	
	private final ClienteRepository clienteRepository;
	// GUARDA O REPOSITORY, ELE QUE ACESSA O BANCO
	
	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}
	
	public Cliente getClienteById(Long id) {
		return clienteRepository.findById(id).orElse(null);
		// PROCURA PELO ID, SE ACHAR RETORNA E SE NAO ACHAR VAI SER NULO
	}
	
	public List<Cliente> getAllClientes(){
		return clienteRepository.findAll();
		// LISTA DOS CLIENTES
	}
	
	public List<Cliente> buscarPorNome(String nome){
		return clienteRepository.findByNome(nome);
	}
	
	public Cliente cadastrarCliente(Cliente cliente){
		return clienteRepository.save(cliente);
	}
	
	public Cliente editarCliente(Cliente cliente){
	    return clienteRepository.save(cliente);
	}
	
	public void deleteCliente(Long id){
		clienteRepository.deleteById(id);
	}
	
	public Cliente converterParaEntity(ClienteRequestDTO dto) { // TRANSFORMA O DTO EM UM CLIENTE
	    Cliente cliente = new Cliente(); // CRIA UM NOVO CLIENTE
	    cliente.setNome(dto.getNome()); // PEGA O NOME DO DTO E COLOCA NO CLIENTE
	    cliente.setEmail(dto.getEmail()); // A MESMA COISA COM O EMAIL
	    return cliente; // E DEPOIS RETORNA ELE
	}
	
	public Cliente update(Long id, ClienteRequestDTO dto) { // ATUALIZA O CLIENTE PELO ID
        Cliente cliente = clienteRepository.findById(id) // PROCURA ELE NO BANCO
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado")); // CASO NAO ENCONTRE VAI APARECER ISSO

        cliente.setNome(dto.getNome());
        cliente.setEmail(dto.getEmail()); // ATUALIZA NOME E EMAIL

        return clienteRepository.save(cliente); // SALVA O CLIENTE E ATUALIZA NO BANCO
    }
}