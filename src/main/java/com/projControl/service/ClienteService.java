package com.projControl.service;

import java.util.List;
import java.util.Optional;

import com.projControl.entity.ClienteEntity;
import com.projControl.repository.ClienteRepository;

public class ClienteService {

	final private ClienteRepository clienteRepository;

	public ClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	public List<ClienteEntity> buscarTodosClientes() {
		return clienteRepository.findAll();
	}

	public ClienteEntity buscarClienteId(Long id) {
		Optional<ClienteEntity> ClienteEntity = clienteRepository.findById(id);
		return ClienteEntity.orElse(null);
	}

	public ClienteEntity salvarCliente(ClienteEntity slvCliente) {
		return clienteRepository.save(slvCliente);
	}

	public ClienteEntity atualizarCliente(Long id, ClienteEntity slvCliente) {
		Optional<ClienteEntity> exeCliente = clienteRepository.findById(id);
		if (exeCliente.isPresent()) {
			slvCliente.setId(id);
			return clienteRepository.save(slvCliente);
		} else {
			return null;
		}
	}

	public Boolean deleteCliente(Long id) {
		Optional<ClienteEntity> exeCliente = clienteRepository.findById(id);
		if (exeCliente.isPresent()) {
			clienteRepository.deleteById(id);
			return true;
		} else {

			return false;
		}
	}

}
