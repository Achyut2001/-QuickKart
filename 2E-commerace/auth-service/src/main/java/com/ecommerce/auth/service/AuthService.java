package com.ecommerce.auth.service;

import com.ecommerce.auth.dto.AuthResponse;
import com.ecommerce.auth.dto.LoginRequest;
import com.ecommerce.auth.dto.UserRegistrationRequest;

public interface AuthService {

    AuthResponse register(UserRegistrationRequest request);
    
    AuthResponse login(LoginRequest request);
    
    boolean validateToken(String token);
    
    String getUsernameFromToken(String token);
}
