package hn.practice.study.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.practice.study.models.ClientType;
import hn.practice.study.services.ClientTypeService;

@RestController
@RequestMapping("/api/clientType")
public class ClientTypeController {

	@Autowired
	private ClientTypeService clientTypeService;

	@GetMapping("/all")
	public List<ClientType> getAll() {
		return this.clientTypeService.getAll();
	}

	@PostMapping("/create")
	public void create(@RequestBody ClientType clientType) {
		this.clientTypeService.create(clientType);
	}
}
