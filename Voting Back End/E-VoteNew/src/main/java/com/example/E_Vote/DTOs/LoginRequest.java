package com.example.E_Vote.DTOs;

public record LoginRequest(
        String email,
        String password
) {}