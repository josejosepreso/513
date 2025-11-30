package hn.practice.study.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hn.practice.study.dto.BookingDto;
import hn.practice.study.models.Booking;
import hn.practice.study.models.Vehicle;
import hn.practice.study.repositories.BookingRepository;
import hn.practice.study.repositories.ClientRepository;
import hn.practice.study.repositories.VehicleRepository;

@Service
public class BookingService {

	@Autowired
	private BookingRepository bookingRepository;

	@Autowired
	private ClientRepository clientRepository;

	@Autowired
	private VehicleRepository vehicleRepository;

	public List<Booking> getAll() {
		return this.bookingRepository.findAll();
	}

	public String create(BookingDto dto) {
		final int vehicleId = dto.getVehicleId();
		final var opt = this.vehicleRepository.findById(vehicleId);

		if (opt.isEmpty()) {
			return String.format("{ \"ok\": false, \"msg\": \"No se encontro vehiculo con id %s\" }", vehicleId);
		}

		final Vehicle vehicle = opt.get();

		if (!vehicle.isAvailable()) {
			return "{ \"ok\": false, \"msg\": \"Vehiculo no esta disponible\" }";
		}

		vehicle.setAvailable(false);

		final int clientId = dto.getClientId();
		final var client = this.clientRepository.findById(clientId);

		if (client.isEmpty()) {
			return String.format("{ \"ok\": false, \"msg\": \"No se encontro cliente con id %s\" }", clientId);
		}

		final double total = vehicle.getVehicleType().getPrice() * 24 * dto.getDays();

		Booking booking = new Booking();
		booking.setClient(client.get());
		booking.setDate(dto.getDate());
		booking.setDays(dto.getDays());
		booking.setTotal(total);

		this.bookingRepository.save(booking);

		return "{ \"ok\": true, \"msg\": \"Success\" }";
	}
}
