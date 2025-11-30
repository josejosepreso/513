package hn.practice.study.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hn.practice.study.models.ClientType;
import hn.practice.study.repositories.ClientTypeRepository;

@Service
public class ClientTypeService {

	@Autowired
	private ClientTypeRepository clientTypeRepository;

	public List<ClientType> getAll() {
		return this.clientTypeRepository.findAll();
	}

	public void create(ClientType clientType) {
		this.clientTypeRepository.save(clientType);
	}
}
