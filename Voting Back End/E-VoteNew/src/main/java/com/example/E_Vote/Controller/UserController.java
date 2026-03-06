package com.example.E_Vote.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.E_Vote.DTOs.ApiResponse;
import com.example.E_Vote.DTOs.LoginRequest;
import com.example.E_Vote.DTOs.RegisterRequest;
import com.example.E_Vote.DTOs.UserYearStatusResponse;
import com.example.E_Vote.Entity.UserEntity;
import com.example.E_Vote.Entity.UserYearStatusEntity;
import com.example.E_Vote.Repository.UserYearStatusRepository;
import com.example.E_Vote.Service.UserService;
import com.example.E_Vote.Repository.UserRepository;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class UserController {
		
	@Autowired
	private UserYearStatusRepository userYearStatusRepository;

	 @Autowired
	    private UserService userService;
	 
	 @Autowired
	 private UserRepository userRepository;

	
	 @PostMapping("/register")
	    public ApiResponse register(@RequestBody RegisterRequest request) {
	        return userService.register(request);
	    }
	    
	    @PostMapping("/login")
	    public ApiResponse login(@RequestBody LoginRequest request) {
	        return userService.login(request);
	    }
	    
	    
	    
	    @PutMapping(
	    	    value = "/update/{id}",
	    	    consumes = "multipart/form-data"
	    	)
	    	@CrossOrigin(origins = "http://localhost:5173")
	    	public ResponseEntity<?> updateUserProfile(
	    	        @PathVariable int id,
	    	        @RequestParam String name,
	    	        @RequestParam String phone,
	    	        @RequestParam String gender,
	    	        @RequestParam String dob,
	    	        @RequestParam(required = false) MultipartFile image
	    	) throws Exception {

	    	    return ResponseEntity.ok(
	    	            userService.updateUserProfile(
	    	                    id, name, phone, gender, dob, image
	    	            )
	    	    );
	    	}



	    
	    @GetMapping("/party")
	    public ResponseEntity<?> viewPoliticalParties() {
	        return ResponseEntity.ok(userService.getAllParties());
	    }
	    
	    
	    @GetMapping("/status/{userId}/{year}")
	    public ResponseEntity<?> getUserStatus(
	            @PathVariable int userId,
	            @PathVariable int year
	    ) {

	        UserYearStatusEntity status =
	            userYearStatusRepository
	                .findByUserIdAndYear(userId, year)
	                .orElse(null);

	        if (status == null) {
	            return ResponseEntity.ok(null);
	        }

	        UserYearStatusResponse response =
	            new UserYearStatusResponse(
	                status.isActive(),
	                status.isHasVoted(),
	                status.getYear()
	            );

	        return ResponseEntity.ok(response);
	    }

	    
	    @PutMapping("/vote/{userId}/{year}")
	    public ResponseEntity<?> markAsVoted(
	            @PathVariable int userId,
	            @PathVariable int year) {

	        return ResponseEntity.ok(
	                userService.markUserAsVoted(userId, year)
	        );
	    }
	    
	    
	  
	    @GetMapping("/user/image/{id}")
	    public ResponseEntity<byte[]> getUserImage(@PathVariable int id) {

	        UserEntity user = userRepository.findById(id)
	                .orElseThrow(() -> new RuntimeException("User not found"));

	        if (user.getImageData() == null) {
	            return ResponseEntity.notFound().build();
	        }

	        return ResponseEntity.ok()
	                .header("Content-Type", user.getImageType())
	                .body(user.getImageData());
	    }




	    
	

}



