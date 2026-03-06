package com.example.E_Vote.DTOs;

public record YearStatusRequest(
	
	int userId,
    int year,
    boolean isActive

) {}
