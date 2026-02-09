package com.example.e_commerce_backend.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String email;
    private String password;
    private String name;
    private String role = "CUSTOMER";
}
