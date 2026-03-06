package com.example.E_Vote.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "political_party")
public class PoliticalPartyEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column(name = "party_name", unique = true, nullable = false)
    private String partyName;
	
	@ManyToOne
	@JoinColumn(name = "admin_id")
	@JsonBackReference
	private AdminEntity admin;
	
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getPartyName() {
		return partyName;
	}


	public void setPartyName(String partyName) {
		this.partyName = partyName;
	}


	public AdminEntity getAdmin() {
		return admin;
	}


	public void setAdmin(AdminEntity admin) {
		this.admin = admin;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}


	@Override
	public String toString() {
		return "PoliticalPartyEntity [id=" + id + ", partyName=" + partyName + ", admin=" + admin + ", createdAt="
				+ createdAt + "]";
	}


	public PoliticalPartyEntity(int id, String partyName, AdminEntity admin, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.partyName = partyName;
		this.admin = admin;
		this.createdAt = createdAt;
	}


	public PoliticalPartyEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	

}
