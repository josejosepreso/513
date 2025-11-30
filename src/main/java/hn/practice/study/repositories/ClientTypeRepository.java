package hn.practice.study.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import hn.practice.study.models.ClientType;

public interface ClientTypeRepository extends JpaRepository<ClientType, Integer> {
	public Optional<ClientType> findByDescription(String description);
}
