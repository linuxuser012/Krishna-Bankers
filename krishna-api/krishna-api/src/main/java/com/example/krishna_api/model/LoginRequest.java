package com.example.krishna_api.model;

import lombok.Data;

import java.security.SecureRandom;

@Data
public class LoginRequest {

    private String email;
    private String password;
}
