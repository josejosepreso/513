package hn.practice.study.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="TBL_VEHICLE_TYPE", schema="SCH_VEHICLES")
@Data
public class VehicleType {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="VEHICLE_TYPE_ID")
	private int vehicleTypeId;

	@Column(nullable = false)
	private String description;

	@Column(name = "PRICE_PER_HOUR", nullable = false)
	private double price;

	@JsonIgnore
	@OneToMany(mappedBy="vehicleType", cascade=CascadeType.ALL)
	private List<Vehicle> vehicle;
}
