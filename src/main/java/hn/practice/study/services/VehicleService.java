package hn.practice.study.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hn.practice.study.dto.VehicleDto;
import hn.practice.study.models.Vehicle;
import hn.practice.study.repositories.VehicleRepository;
import hn.practice.study.repositories.VehicleTypeRepository;

@Service
public class VehicleService {
	
	@Autowired
	private VehicleRepository vehicleRepository;

	@Autowired
	private VehicleTypeRepository vehicleTypeRepository;

	public List<VehicleDto> getAll() {
		return this.vehicleRepository.findAll()
			.stream()
			.map(Vehicle::toDto)
			.toList();
	}

	public void create(VehicleDto dto) {
		if (dto == null) {
			return;
		}

		Vehicle vehicle = new Vehicle();
		vehicle.setModel(dto.getModel());
		vehicle.setYear(dto.getYear());
		vehicle.setAvailable(dto.isAvailable());

		this.vehicleTypeRepository
			.getByDescription(dto.getVehicleTypeDescription())
			.ifPresent(vehicleType -> vehicle.setVehicleType(vehicleType));

		this.vehicleRepository.save(vehicle);
	}

	public VehicleDto getById(int id) {
		return this.vehicleRepository.findById(id)
			.map(vehicle -> vehicle.toDto())
			.orElse(null);
	}
}
