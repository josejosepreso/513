package hn.practice.study.models;

import java.sql.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import hn.practice.study.dto.ClientDto;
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
@Table(name="TBL_CLIENTS", schema="SCH_CLIENTS")
@Data
public class Client {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="CLIENT_ID")
	private int clientId;

	@Column(name="FIRST_NAME")
	private String name;

	@Column(name="LAST_NAME")
	private String lastName;

	@Column(name="JOIN_DATE")
	private Date joinDate;

	@ManyToOne
	@JoinColumn(name="CLIENT_TYPE_ID", referencedColumnName="CLIENT_TYPE_ID")
	private ClientType clientType;

	@JsonIgnore
	@OneToMany(mappedBy="client", cascade=CascadeType.ALL)
	private List<Booking> bookings;

	public ClientDto toDto() {
		final String date = this.joinDate.toString();
		final String clientTypeDescription = this.clientType.getDescription();

		return new ClientDto(this.name, this.lastName, date, clientTypeDescription);
	}
}
