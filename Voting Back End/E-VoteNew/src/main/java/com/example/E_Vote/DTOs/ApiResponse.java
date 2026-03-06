package com.example.E_Vote.DTOs;

public record ApiResponse(
        boolean success,
        String message,
        Object data
) {}