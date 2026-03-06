package com.example.E_Vote.Entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="users")
public class UserEntity {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column
	private String name;
	
	@Column(length = 150 ,unique = true)
	private String email;
	
	@Column(unique = true)
	private String phone;

	@Column(length = 250)
	private String password;
	
	// nalu
	private LocalDate dob;
	
	@Enumerated(EnumType.STRING)
	private Gender gender;
	
	//rendu
	private String imageName;
	
	// munu
    private String imageType;
    
    
    // onuuu
    @Lob
    @Column(columnDefinition = "LONGBLOB")
    private byte[] imageData;
    
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;
    

    
    @JsonManagedReference
    @OneToMany(mappedBy = "user")
    private List<UserYearStatusEntity> useryearstatus;




	public int getId() {
		return id;
	}




	public void setId(int id) {
		this.id = id;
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




	public String getPhone() {
		return phone;
	}




	public void setPhone(String phone) {
		this.phone = phone;
	}




	public String getPassword() {
		return password;
	}




	public void setPassword(String password) {
		this.password = password;
	}




	public LocalDate getDob() {
		return dob;
	}




	public void setDob(LocalDate dob) {
		this.dob = dob;
	}




	public Gender getGender() {
		return gender;
	}




	public void setGender(Gender gender) {
		this.gender = gender;
	}




	public String getImageName() {
		return imageName;
	}




	public void setImageName(String imageName) {
		this.imageName = imageName;
	}




	public String getImageType() {
		return imageType;
	}




	public void setImageType(String imageType) {
		this.imageType = imageType;
	}




	public byte[] getImageData() {
		return imageData;
	}




	public void setImageData(byte[] imageData) {
		this.imageData = imageData;
	}




	public LocalDateTime getCreatedAt() {
		return createdAt;
	}




	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}




	public List<UserYearStatusEntity> getUseryearstatus() {
		return useryearstatus;
	}




	public void setUseryearstatus(List<UserYearStatusEntity> useryearstatus) {
		this.useryearstatus = useryearstatus;
	}




	@Override
	public String toString() {
		return "UserEntity [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", password="
				+ password + ", dob=" + dob + ", gender=" + gender + ", imageName=" + imageName + ", imageType="
				+ imageType + ", imageData=" + Arrays.toString(imageData) + ", createdAt=" + createdAt
				+ ", useryearstatus=" + useryearstatus + "]";
	}




	public UserEntity(int id, String name, String email, String phone, String password, LocalDate dob, Gender gender,
			String imageName, String imageType, byte[] imageData, LocalDateTime createdAt,
			List<UserYearStatusEntity> useryearstatus) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.password = password;
		this.dob = dob;
		this.gender = gender;
		this.imageName = imageName;
		this.imageType = imageType;
		this.imageData = imageData;
		this.createdAt = createdAt;
		this.useryearstatus = useryearstatus;
	}




	public UserEntity() {
		super();
		// TODO Auto-generated constructor stub
	}

}
