package com.example.E_Vote.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.E_Vote.DTOs.AddPartyRequest;
import com.example.E_Vote.DTOs.AdminRegisterRequest;
import com.example.E_Vote.DTOs.ApiResponse;
import com.example.E_Vote.DTOs.LoginRequest;
import com.example.E_Vote.DTOs.YearStatusRequest;
import com.example.E_Vote.Entity.AdminEntity;
import com.example.E_Vote.Entity.PoliticalPartyEntity;
import com.example.E_Vote.Entity.Role;
import com.example.E_Vote.Entity.UserEntity;
import com.example.E_Vote.Entity.UserYearStatusEntity;
import com.example.E_Vote.Repository.AdminRepository;
import com.example.E_Vote.Repository.PoliticalPartyRepository;
import com.example.E_Vote.Repository.UserRepository;
import com.example.E_Vote.Repository.UserYearStatusRepository;

@Service
public class AdminService {
	
	@Autowired
	UserRepository userRepo;
	
	 @Autowired
	 AdminRepository adminRepository;
	 
	 @Autowired
	    private PoliticalPartyRepository politicalPartyRepository;
	
	/* public void AdminServiceImpl1(AdminRepository adminRepository) {
	        this.adminRepository = adminRepository;
	    }
	
	
	 public void AdminServiceImpl(AdminRepository adminRepository) {
	        this.adminRepository = adminRepository;
	    }*/
	 		
	 	// ADMIN REGISTER
		 public ApiResponse registerAdmin(AdminRegisterRequest request) {

		        // Duplicate email check
		        if (adminRepository.findByEmail(request.email()).isPresent()) {
		            return new ApiResponse(false,"Admin already exists",null);
		        }

		        AdminEntity admin = new AdminEntity();
		        admin.setName(request.name());
		        admin.setEmail(request.email());
		        admin.setPassword(request.password());
		        admin.setRole(Role.ADMIN);

		        adminRepository.save(admin);

		        return new ApiResponse(true,"Admin registered successfully",null);
		    }

		    // ADMIN LOGIN
		    public ApiResponse loginAdmin(LoginRequest request) {

		        AdminEntity admin = adminRepository
		                .findByEmail(request.email())
		                .orElse(null);

		        if (admin == null || !admin.getPassword().equals(request.password())) {
		            return new ApiResponse(false,"Invalid admin credentials",null);
		        }

		        return new ApiResponse(true,"Admin login successful", admin);
		    }

		    // TO GET ALL USERS 
			public Object getAllUsers() {
				return userRepo.findAll();
			}


		/*	public String addPoliticalParty(PoliticalPartyEntity party) {
				
				 if (politicalPartyRepository.existsByPartyName(party.getPartyName())) {
				        return "Political party already exists";
				    }

				    politicalPartyRepository.save(party);
				    return "Political party added successfully";
			}*/
			
			public String addPoliticalParty(AddPartyRequest request) {

			    // 1. Check duplicate party
			    if (politicalPartyRepository.existsByPartyName(request.partyName())) {
			        return "Political party already exists";
			    }

			    // 2. Fetch admin
			    AdminEntity admin = adminRepository.findById((long) request.adminId())
			            .orElseThrow(() -> new RuntimeException("Admin not found"));

			    // 3. Create party
			    PoliticalPartyEntity party = new PoliticalPartyEntity();
			    party.setPartyName(request.partyName());

			    // ✅ THIS LINE SETS admin_id
			    party.setAdmin(admin);

			    // 4. Save
			    politicalPartyRepository.save(party);

			    return "Political party added successfully";
			}
			
			
			
			public String deletePoliticalParty(int partyId) {

			    PoliticalPartyEntity party = politicalPartyRepository.findById(partyId)
			            .orElseThrow(() -> new RuntimeException("Political party not found"));

			    politicalPartyRepository.delete(party);

			    return "Political party deleted successfully";
			}

			
			public String updatePoliticalParty(int partyId, String newPartyName) {

			    PoliticalPartyEntity party = politicalPartyRepository.findById(partyId)
			            .orElseThrow(() -> new RuntimeException("Political party not found"));

			    // Optional: avoid duplicate party names
			    if (politicalPartyRepository.existsByPartyName(newPartyName)) {
			        return "Political party name already exists";
			    }

			    party.setPartyName(newPartyName);
			    politicalPartyRepository.save(party);

			    return "Political party updated successfully";
			}
			
			
			@Autowired
			private UserRepository userRepository;

			@Autowired
			private UserYearStatusRepository userYearStatusRepository;

			public ApiResponse addYearlyStatus(YearStatusRequest request) {

			    UserEntity user = userRepository.findById(request.userId())
			            .orElse(null);

			    if (user == null) {
			        return new ApiResponse(false, "User not found", null);
			    }

			    if (userYearStatusRepository
			            .findByUserIdAndYear(request.userId(), request.year())
			            .isPresent()) {

			        return new ApiResponse(false,
			                "Yearly status already exists",
			                null);
			    }

			    UserYearStatusEntity status = new UserYearStatusEntity();
			    status.setUser(user);
			    status.setYear(request.year());
			    status.setActive(request.isActive());
			    status.setHasVoted(false);
			    status.setLastLogin(null);

			    userYearStatusRepository.save(status);

			    return new ApiResponse(true,
			            "Yearly status added successfully",
			            status);
			}

	
}
