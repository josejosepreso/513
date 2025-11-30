package hn.practice.study.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hn.practice.study.models.VehicleType;
import hn.practice.study.repositories.VehicleTypeRepository;

@Service
public class VehicleTypeService {
	
	@Autowired
	private VehicleTypeRepository vehicleTypeRepository;

	public List<VehicleType> getAll() {
		return this.vehicleTypeRepository.findAll();
	}

	public void create(VehicleType vehicleType) {
		this.vehicleTypeRepository.save(vehicleType);
	}
}
