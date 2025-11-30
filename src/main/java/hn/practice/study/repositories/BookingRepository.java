package hn.practice.study.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import hn.practice.study.models.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
	
}
