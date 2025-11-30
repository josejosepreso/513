package hn.practice.study.dto;

import hn.practice.study.models.Client;
import lombok.Data;

@Data
public class ClientDto {
	private final String firstName;
	private final String lastName;
	private final String joinDate;
	private final String clientTypeDescription;

	public ClientDto(Client client) {
		this.firstName = client.getName();
		this.lastName = client.getLastName();
		this.joinDate = client.getJoinDate().toString();
		this.clientTypeDescription = client.getClientType().getDescription();
	}
}
