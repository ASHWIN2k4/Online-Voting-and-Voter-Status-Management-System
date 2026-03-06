package com.example.E_Vote.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.E_Vote.DTOs.AddPartyRequest;
import com.example.E_Vote.DTOs.AdminRegisterRequest;
import com.example.E_Vote.DTOs.ApiResponse;
import com.example.E_Vote.DTOs.LoginRequest;
import com.example.E_Vote.DTOs.YearStatusRequest;
import com.example.E_Vote.Entity.AdminEntity;
import com.example.E_Vote.Entity.PoliticalPartyEntity;
import com.example.E_Vote.Service.AdminService;



@RestController
@RequestMapping ("/admin")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminController {
	
	@Autowired
    private AdminService adminService;



    @PostMapping("/register")
    public ApiResponse registerAdmin(@RequestBody AdminRegisterRequest request) {
        return adminService.registerAdmin(request);
    }

    @PostMapping("/login")
    public ApiResponse loginAdmin(@RequestBody LoginRequest request) {
        return adminService.loginAdmin(request);
    }
    
    @GetMapping("/users")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUsers());
    }
    
    @PostMapping("/party")
    public ResponseEntity<?> addPoliticalParty(@RequestBody AddPartyRequest party) {
        return ResponseEntity.ok(adminService.addPoliticalParty(party));
    }
    
    @DeleteMapping("/party/{id}")
    public ResponseEntity<?> deleteParty(@PathVariable int id) {
        return ResponseEntity.ok(adminService.deletePoliticalParty(id));
    }

    @PutMapping("/party/{id}")
    public ResponseEntity<?> updateParty(
            @PathVariable int id,
            @RequestParam String partyName) {

        return ResponseEntity.ok(adminService.updatePoliticalParty(id, partyName));
    }
    
    @PostMapping("/yearStatus")
    public ApiResponse addYearStatus(@RequestBody YearStatusRequest request) {
        return adminService.addYearlyStatus(request);
    }


}
