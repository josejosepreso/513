package hn.practice.study.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import hn.practice.study.models.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {
	
}
