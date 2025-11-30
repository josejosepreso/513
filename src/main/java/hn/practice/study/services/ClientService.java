package hn.practice.study.services;

import java.sql.Date;
import java.util.List;

import hn.practice.study.repositories.ClientRepository;
import hn.practice.study.repositories.ClientTypeRepository;
import hn.practice.study.dto.ClientDto;
import hn.practice.study.models.Client;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClientService {

	@Autowired
	private ClientRepository clientRepository;

	@Autowired
	private ClientTypeRepository clientTypeRepository;

	public List<ClientDto> getAll() {
		return this.clientRepository.findAll()
			.stream()
			.map(Client::toDto)
			.toList();
	}

	public void create(ClientDto dto) {
		if (dto == null) {
			return;
		}

		Client client = new Client();
		client.setName(dto.getFirstName());
		client.setLastName(dto.getLastName());
		client.setJoinDate(Date.valueOf(dto.getJoinDate()));

		this.clientTypeRepository
			.findByDescription(dto.getClientTypeDescription())
			.ifPresent(clientType -> client.setClientType(clientType));

		this.clientRepository.save(client);
	}

	public ClientDto getById(int id) {
		return this.clientRepository.findById(id)
			.map(client -> client.toDto())
			.orElse(null);
	}
}
