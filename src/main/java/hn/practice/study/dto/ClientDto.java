package hn.practice.study.dto;

import lombok.Data;

@Data
public class ClientDto {
	private final String firstName;
	private final String lastName;
	private final String joinDate;
	private final String clientTypeDescription;
}
