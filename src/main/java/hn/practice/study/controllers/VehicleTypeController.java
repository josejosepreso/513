package hn.practice.study.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.practice.study.models.VehicleType;
import hn.practice.study.services.VehicleTypeService;

@RestController
@RequestMapping("/api/vehicleType")
public class VehicleTypeController {

	@Autowired
	private VehicleTypeService vehicleTypeService;

	@GetMapping("/all")
	public List<VehicleType> getAll() {
		return this.vehicleTypeService.getAll();
	}

	@PostMapping("/create")
	public void create(@RequestBody VehicleType vehicleType) {
		this.vehicleTypeService.create(vehicleType);
	}
}