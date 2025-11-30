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
@Table(name = "TBL_CLIENT_TYPE", schema = "SCH_CLIENTS")
@Data
public class ClientType {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "CLIENT_TYPE_ID")
	private int clientTypeId;

	@Column(name = "DESCRIPTION", nullable = false)
	private String description;

	@JsonIgnore
	@OneToMany(mappedBy = "clientType", cascade = CascadeType.ALL)
	private List<Client> clients;
}
