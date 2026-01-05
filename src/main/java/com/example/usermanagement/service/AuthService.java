package com.example.usermanagement.service;

import com.example.usermanagement.dto.auth.LoginDto;
import com.example.usermanagement.dto.auth.RegisterDto;
import com.example.usermanagement.dto.response.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginDto loginDto);
    void register(RegisterDto registerDto);
}
