package hn.practice.study.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.practice.study.dto.VehicleDto;
import hn.practice.study.services.VehicleService;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

	@Autowired
	private VehicleService vehicleService;

	@GetMapping("/all")
	public List<VehicleDto> getAll() {
		return this.vehicleService.getAll();
	}

	@PostMapping("/create")
	public void create(@RequestBody VehicleDto dto) {
		this.vehicleService.create(dto);
	}

	@GetMapping("/{id}")
	public VehicleDto getById(@PathVariable String id) {
		return this.vehicleService.getById(Integer.parseInt(id));
	}
}
