package com.example.E_Vote.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.E_Vote.DTOs.ApiResponse;
import com.example.E_Vote.DTOs.LoginRequest;
import com.example.E_Vote.DTOs.RegisterRequest;
import com.example.E_Vote.DTOs.UserDataResponse;
import com.example.E_Vote.Entity.Gender;
import com.example.E_Vote.Entity.PoliticalPartyEntity;
import com.example.E_Vote.Entity.UserEntity;
import com.example.E_Vote.Entity.UserYearStatusEntity;
import com.example.E_Vote.Repository.PoliticalPartyRepository;
import com.example.E_Vote.Repository.UserRepository;
import com.example.E_Vote.Repository.UserYearStatusRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Year;
import java.util.List;

@Service
public class UserService {
	
	 @Autowired
	    private UserRepository userRepository;

	 public ApiResponse register(RegisterRequest request) {

	        // Check if email already exists
	        if (userRepository.findByEmail(request.email()).isPresent()) {
	            return new ApiResponse(false, "Email already exists",null);
	        }

	        // Create user
	        UserEntity user = new UserEntity();
	        user.setName(request.name());
	        user.setEmail(request.email());
	        user.setPassword(request.password()); 

	        userRepository.save(user);

	        return new ApiResponse(true, "User registered successfully",null);
	    }
	 
	 
	 
	 
	 
	    
	    // Login method
	 public ApiResponse login(LoginRequest request) {

		    UserEntity user = userRepository
		            .findByEmail(request.email())
		            .orElse(null);

		    // validate credentials
		    if (user == null || !user.getPassword().equals(request.password())) {
		        return new ApiResponse(false,"Invalid email or password", null);
		    }

		    // Get current year
		    int currentYear = Year.now().getValue();

		    // Find yearly status
		    UserYearStatusEntity status = userYearStatusRepository
		            .findByUserIdAndYear(user.getId(), currentYear)
		            .orElse(null);
		 //If status not exists → create
		    if (status == null) {
		        status = new UserYearStatusEntity();
		        status.setUser(user);
		        status.setYear(currentYear);
		        status.setActive(true);
		        status.setHasVoted(false);
		    }
		    
		    status.setLastLogin(LocalDateTime.now());
		    
		    userYearStatusRepository.save(status);
		    
		    UserDataResponse userData = new UserDataResponse(
		    	    user.getId(),
		    	    user.getName(),
		    	    user.getEmail(),
		    	    user.getPhone(),
		    	    user.getDob(),
		    	    user.getImageName(),
		    	    user.getImageType()
		    	);

		    return new ApiResponse(true,"Login successful",userData);
		}
	 
	 
	 

	 
	 @Autowired
	 private UserRepository userRepo;

	 public ApiResponse updateUserProfile(
	         int id,
	         String name,
	         String phone,
	         String gender,
	         String dob,
	         MultipartFile image
	 ) throws Exception {

	     UserEntity existingUser = userRepo.findById(id)
	             .orElseThrow(() -> new RuntimeException("User not found"));

	     existingUser.setName(name);
	     existingUser.setPhone(phone);
	     existingUser.setGender(Gender.valueOf(gender.toUpperCase()));

	     existingUser.setDob(LocalDate.parse(dob));

	     if (image != null && !image.isEmpty()) {
	         existingUser.setImageName(image.getOriginalFilename());
	         existingUser.setImageType(image.getContentType());
	         existingUser.setImageData(image.getBytes());
	     }

	     userRepo.save(existingUser);

	     return new ApiResponse(true, "User profile updated successfully", existingUser);
	 }

	     
	     
	     
	     @Autowired
	     private PoliticalPartyRepository partyRepo;

	     public List<PoliticalPartyEntity> getAllParties() {
	         return partyRepo.findAll();
	     }
	     
	     
	     @Autowired
	     private UserYearStatusRepository userYearStatusRepository;

	     @Autowired
	     private UserRepository userRepository1;

	     public ApiResponse getYearlyActiveStatus(int userId, int year) {

	         // Check user exists
	         if (!userRepository1.existsById(userId)) {
	             return new ApiResponse(false, "User not found", null);
	         }

	         UserYearStatusEntity status = userYearStatusRepository
	                 .findByUserIdAndYear(userId, year)
	                 .orElse(null);

	         if (status == null) {
	             return new ApiResponse(false,
	                     "No yearly status found for year " + year,
	                     null);
	         }

	         return new ApiResponse(true, "Yearly status fetched", status);
	     }
	     
	     
	     public ApiResponse markUserAsVoted(int userId, int year) {

	    	    UserYearStatusEntity status = userYearStatusRepository
	    	            .findByUserIdAndYear(userId, year)
	    	            .orElse(null);

	    	    if (status == null) {
	    	        return new ApiResponse(false,
	    	                "Yearly status not found for this user",
	    	                null);
	    	    }

	    	    if (!status.isActive()) {
	    	        return new ApiResponse(false,
	    	                "User is not active for this year",
	    	                null);
	    	    }

	    	    if (status.isHasVoted()) {
	    	        return new ApiResponse(false,
	    	                "User has already voted",
	    	                null);
	    	    }

	    	    status.setHasVoted(true);
	    	    userYearStatusRepository.save(status);

	    	    return new ApiResponse(true,
	    	            "User marked as voted successfully",
	    	            null);
	    	}



	     
	 }



