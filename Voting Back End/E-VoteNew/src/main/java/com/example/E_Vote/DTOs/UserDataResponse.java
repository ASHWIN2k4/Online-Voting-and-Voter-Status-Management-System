package com.example.E_Vote.DTOs;

import java.time.LocalDate;

public record UserDataResponse(
	    int id,
	    String name,
	    String email,
	    String phone,
	    LocalDate dob,
	    String imageName,
	    String imageType
	) {}