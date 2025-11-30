package hn.practice.study.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hn.practice.study.dto.BookingDto;
import hn.practice.study.models.Booking;
import hn.practice.study.services.BookingService;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

	@Autowired
	private BookingService bookingService;

	@GetMapping("/all")
	public List<Booking> getAll() {
		return this.bookingService.getAll();
	}

	@PostMapping("/create")
	public String create(@RequestBody BookingDto dto) {
		return this.bookingService.create(dto);
	}
}
