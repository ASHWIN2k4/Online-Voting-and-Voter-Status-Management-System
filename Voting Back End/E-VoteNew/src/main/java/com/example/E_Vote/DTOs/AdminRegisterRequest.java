package com.example.E_Vote.DTOs;

public record AdminRegisterRequest(
        String name,
        String email,
        String password
) {}