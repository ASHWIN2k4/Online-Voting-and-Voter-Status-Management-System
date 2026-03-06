package com.example.E_Vote.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.E_Vote.Entity.AdminEntity;
import com.example.E_Vote.Service.AdminService;

@RestController
@RequestMapping ("/admin")
public class AdminController {
	
 @Autowired //object automatic ahh create panikum
 AdminService adminserv;
 
 @PostMapping("/register")
 public ResponseEntity<?> Register(@RequestBody AdminEntity adminent){
	 
	 System.out.println(adminent);
	 
	 return adminserv.register(adminent);
 }
	
}
