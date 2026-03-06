package com.example.E_Vote.DTOs;

public record RegisterRequest(
        String name,
        String email,
        String phone,
        String password
) {}
