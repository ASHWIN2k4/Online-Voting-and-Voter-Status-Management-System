package com.example.E_Vote.DTOs;

public record UserYearStatusResponse(
	boolean isActive,
    boolean hasVoted,
    int year
) {}
