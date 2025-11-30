package hn.practice.study.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import hn.practice.study.models.VehicleType;

public interface VehicleTypeRepository extends JpaRepository<VehicleType, Integer> {
	public Optional<VehicleType> getByDescription(String description);
}
