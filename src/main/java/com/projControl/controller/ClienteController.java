package com.projControl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projControl.entity.ClienteEntity;
import com.projControl.service.ClienteService;

@RestController
@RequestMapping("/Cliente")

public class ClienteController {

	@Autowired
	private ClienteService clienteService;

	public ClienteController(ClienteService clienteService) {
		this.clienteService = clienteService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<ClienteEntity> buscarPorId(@PathVariable Long id) {
		ClienteEntity cliente = clienteService.buscarClienteId(id);

		if (cliente != null) {
			return ResponseEntity.ok(cliente);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("{/}")
	public ResponseEntity <List<ClienteEntity>> buscarTodosClientes(){
		List<ClienteEntity> cliente = clienteService.buscarTodosClientes();
		return ResponseEntity.ok(cliente);
	}
	
	@PostMapping("{/}")
	public ResponseEntity<ClienteEntity> salvarCliente(@RequestBody ClienteEntity cliente){
		ClienteEntity saveCliente = clienteService.salvarCliente(cliente);
		return ResponseEntity.status(HttpStatus.CREATED).body(saveCliente);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<ClienteEntity> alteraCliente(@PathVariable Long id, @RequestBody ClienteEntity cliente){
		ClienteEntity altCliente = clienteService.atualizarCliente(id, cliente);
		if (altCliente != null) {
			return ResponseEntity.ok(altCliente);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ClienteEntity> deletarCliente(@PathVariable Long id){
		boolean apgCliente = clienteService.deleteCliente(id);
		if(apgCliente) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	
}
