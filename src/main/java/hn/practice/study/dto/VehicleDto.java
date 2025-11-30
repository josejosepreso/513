package hn.practice.study.dto;

import hn.practice.study.models.Vehicle;
import lombok.Data;

@Data
public class VehicleDto {
	private final String model;
	private final int year;
	private final boolean available;
	private final String vehicleTypeDescription;

	public VehicleDto(Vehicle vehicle) {
		this.model = vehicle.getModel();
		this.year = vehicle.getYear();
		this.available = vehicle.isAvailable();
		this.vehicleTypeDescription = vehicle.getVehicleType().getDescription();
	}
}
