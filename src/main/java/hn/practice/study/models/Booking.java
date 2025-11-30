package hn.practice.study.models;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="TBL_BOOKINGS", schema="SCH_BOOKINGS")
@Data
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="BOOKING_ID")
	private int bookingId;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="CLIENT_ID", referencedColumnName="CLIENT_ID")
	private Client client;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name="VEHICLE_ID", referencedColumnName="VEHICLE_ID")
	private Vehicle vehicle;

	private Date date;

	private int days;

	private double total;
}
