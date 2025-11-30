package hn.practice.study.dto;

import lombok.Data;

@Data
public class VehicleDto {
	private final String model;
	private final int year;
	private final boolean available;
	private final String vehicleTypeDescription;
}
