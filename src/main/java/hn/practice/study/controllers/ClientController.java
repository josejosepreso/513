package hn.practice.study.controllers;

import java.util.List;

import hn.practice.study.dto.ClientDto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.practice.study.services.ClientService;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

	@Autowired
	private ClientService clientService;

	@GetMapping("/all")
	public List<ClientDto> getAll() {
		return this.clientService.getAll();
	}

	@PostMapping("/create")
	public void create(@RequestBody ClientDto dto) {
		this.clientService.create(dto);
	}

	@GetMapping("/{id}")
	public ClientDto getById(@PathVariable String id) {
		return this.clientService.getById(Integer.parseInt(id));
	}
}
