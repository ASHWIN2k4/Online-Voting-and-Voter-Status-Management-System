package com.example.E_Vote.Entity;
import java.util.List;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table (name ="admin")
public class AdminEntity {
	
	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	@Column(name = "a_id")
	private int aid;
	
	
	private String name;
	
	@Column(unique = true)
	private String email;
	
	private String password;
	
	@Enumerated(EnumType.STRING)
	private Role role= Role.ADMIN;
	
	 @CreationTimestamp
	    @Column(updatable = false)
	    private LocalDateTime createdAt;

	 
//	 private PoliticalPartyEntity politicalpartyentity;
	 
	// @OneToMany(mappedBy = "admin")
	 @OneToMany(mappedBy = "admin",cascade = CascadeType.ALL )
	 @JsonManagedReference
	 private List<PoliticalPartyEntity> politicalparties;


	 public int getAid() {
		 return aid;
	 }


	 public void setAid(int aid) {
		 this.aid = aid;
	 }


	 public String getName() {
		 return name;
	 }


	 public void setName(String name) {
		 this.name = name;
	 }


	 public String getEmail() {
		 return email;
	 }


	 public void setEmail(String email) {
		 this.email = email;
	 }


	 public String getPassword() {
		 return password;
	 }


	 public void setPassword(String password) {
		 this.password = password;
	 }


	 public Role getRole() {
		 return role;
	 }


	 public void setRole(Role role) {
		 this.role = role;
	 }


	 public LocalDateTime getCreatedAt() {
		 return createdAt;
	 }


	 public void setCreatedAt(LocalDateTime createdAt) {
		 this.createdAt = createdAt;
	 }


	 public List<PoliticalPartyEntity> getPoliticalparties() {
		 return politicalparties;
	 }


	 public void setPoliticalparties(List<PoliticalPartyEntity> politicalparties) {
		 this.politicalparties = politicalparties;
	 }


	 @Override
	 public String toString() {
		return "AdminEntity [aid=" + aid + ", name=" + name + ", email=" + email + ", password=" + password + ", role="
				+ role + ", createdAt=" + createdAt + ", politicalparties=" + politicalparties + "]";
	 }


	 public AdminEntity(int aid, String name, String email, String password, Role role, LocalDateTime createdAt,
			List<PoliticalPartyEntity> politicalparties) {
		super();
		this.aid = aid;
		this.name = name;
		this.email = email;
		this.password = password;
		this.role = role;
		this.createdAt = createdAt;
		this.politicalparties = politicalparties;
	 }


	 public AdminEntity() {
		super();
		// TODO Auto-generated constructor stub
	 }
	 
	 

}
