package hn.practice.study.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import hn.practice.study.models.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Integer> {
	
}
