package hn.practice.study.dto;

import java.sql.Date;

import lombok.Data;

@Data
public class BookingDto {
	private final int clientId;
	private final int vehicleId;
	private final Date date;
	private final int days;
}
