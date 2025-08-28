package com.ecommerce.auth.service;

import com.ecommerce.auth.dto.UserDto;
import com.ecommerce.auth.dto.UserRegistrationRequest;
import com.ecommerce.auth.entity.User;

public interface UserService {

    UserDto registerUser(UserRegistrationRequest request);
    
    UserDto getUserById(Long id);
    
    UserDto getUserByUsername(String username);
    
    UserDto getUserByEmail(String email);
    
    boolean existsByUsername(String username);
    
    boolean existsByEmail(String email);
}
