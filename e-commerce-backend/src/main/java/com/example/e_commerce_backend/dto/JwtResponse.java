package com.example.e_commerce_backend.dto;

import lombok.Data;

@Data
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private String role;
    private Long userId;
}
