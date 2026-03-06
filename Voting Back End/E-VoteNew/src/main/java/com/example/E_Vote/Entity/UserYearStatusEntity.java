package com.example.E_Vote.Entity;


import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "user_year_status", uniqueConstraints =@UniqueConstraint(columnNames = { "user_id", "year"}))
public class UserYearStatusEntity {

	@Id
	@GeneratedValue(strategy =  GenerationType.IDENTITY)
	private int id;
	
	@JsonBackReference
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private UserEntity user;
	
	private int year;
	
	@Column(name = "is_active")
	private boolean isActive;
	
	@Column(name = "has_voted")
	private boolean hasVoted;
	
	private LocalDateTime lastLogin;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public UserEntity getUser() {
		return user;
	}

	public void setUser(UserEntity user) {
		this.user = user;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public boolean isHasVoted() {
		return hasVoted;
	}

	public void setHasVoted(boolean hasVoted) {
		this.hasVoted = hasVoted;
	}

	public LocalDateTime getLastLogin() {
		return lastLogin;
	}

	public void setLastLogin(LocalDateTime lastLogin) {
		this.lastLogin = lastLogin;
	}

	@Override
	public String toString() {
		return "UserYearStatusEntity [id=" + id + ", user=" + user + ", year=" + year + ", isActive=" + isActive
				+ ", hasVoted=" + hasVoted + ", lastLogin=" + lastLogin + "]";
	}

	public UserYearStatusEntity(int id, UserEntity user, int year, boolean isActive, boolean hasVoted,
			LocalDateTime lastLogin) {
		super();
		this.id = id;
		this.user = user;
		this.year = year;
		this.isActive = isActive;
		this.hasVoted = hasVoted;
		this.lastLogin = lastLogin;
	}

	public UserYearStatusEntity() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
