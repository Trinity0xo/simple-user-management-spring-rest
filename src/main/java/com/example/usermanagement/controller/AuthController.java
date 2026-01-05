package com.example.usermanagement.controller;

import com.example.usermanagement.dto.auth.LoginDto;
import com.example.usermanagement.dto.auth.RegisterDto;
import com.example.usermanagement.dto.response.LoginResponse;
import com.example.usermanagement.dto.response.RestApiResponse;
import com.example.usermanagement.service.AuthService;
import com.example.usermanagement.util.ResponseUtil;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<RestApiResponse<LoginResponse>> login(
            @Valid @RequestBody LoginDto loginDto) {
        LoginResponse loginResponse = authService.login(loginDto);
        return ResponseEntity.ok(
                ResponseUtil.success(loginResponse, "Login successful")
        );
    }

    @PostMapping("/register")
    public ResponseEntity<RestApiResponse<Void>> register(
            @Valid @RequestBody RegisterDto registerDto) {
        authService.register(registerDto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ResponseUtil.success(null, "User registered successfully"));
    }

}
