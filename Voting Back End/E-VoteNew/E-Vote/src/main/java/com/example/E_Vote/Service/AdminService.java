package com.example.E_Vote.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.E_Vote.Entity.AdminEntity;
import com.example.E_Vote.Repository.AdminRepository;

@Service
public class AdminService {

	@Autowired
	AdminRepository adminrepo;
	public ResponseEntity<?> register(AdminEntity adminent) {
		
		AdminEntity ex = adminrepo.findByEmail(adminent.getEmail());
		if (ex == null) {
			adminrepo.save(adminent);
			return ResponseEntity.status(HttpStatus.OK).body("Registration Success !");
		}
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("User email Already Exist");
		
	}
	
}
