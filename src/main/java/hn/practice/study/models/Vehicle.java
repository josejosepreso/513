package hn.practice.study.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import hn.practice.study.dto.VehicleDto;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="TBL_VEHICLES", schema="SCH_VEHICLES")
@Data
public class Vehicle {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="VEHICLE_ID")
	private int vehicleId;

	@Column(name="BRAND")
	private String model;	

	private int year;

	private boolean available;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="VEHICLE_TYPE_ID", referencedColumnName="VEHICLE_TYPE_ID")
	private VehicleType vehicleType;

	@JsonIgnore
	@OneToMany(mappedBy="vehicle", cascade=CascadeType.ALL)
	private List<Booking> bookings;

	public VehicleDto toDto() {
		final String vehicleTypeDescription = this.vehicleType.getDescription();
		return new VehicleDto(this.model, this.year, this.available, vehicleTypeDescription);
	}
}
