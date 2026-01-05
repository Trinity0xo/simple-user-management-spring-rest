package com.example.usermanagement.service.impl;

import com.example.usermanagement.dto.auth.LoginDto;
import com.example.usermanagement.dto.auth.RegisterDto;
import com.example.usermanagement.dto.response.LoginResponse;
import com.example.usermanagement.dto.user.CreateUserDto;
import com.example.usermanagement.exception.custom.ConflictException;
import com.example.usermanagement.model.User;
import com.example.usermanagement.service.AuthService;
import com.example.usermanagement.service.UserService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class AuthServiceImpl implements AuthService {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;

    public AuthServiceImpl(UserService userService, AuthenticationManager authenticationManager, JwtEncoder jwtEncoder) {
        this.userService = userService;
        this.authenticationManager = authenticationManager;
        this.jwtEncoder = jwtEncoder;
    }

    @Override
    public LoginResponse login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getEmail(),
                        loginDto.getPassword()
                )
        );

        User user = userService.findByEmail(loginDto.getEmail());
        Instant now = Instant.now();
        long expiry = 24L;

        JwtClaimsSet claims = JwtClaimsSet.builder()
                .issuer("self")
                .issuedAt(now)
                .expiresAt(now.plus(expiry, ChronoUnit.HOURS))
                .subject(user.getEmail())
                .claim("userId", user.getId())
                .claim("name", user.getName())
                .claim("email", user.getEmail())
                .build();

        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();

        LoginResponse response = new LoginResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setAccess_token(token);

        return response;
    }

    @Override
    public void register(RegisterDto registerDto) {
        if(this.userService.existsByEmail(registerDto.getEmail())) {
            throw new ConflictException("User with this email already exists");
        }

        CreateUserDto createUserDto = new CreateUserDto();
        createUserDto.setName(registerDto.getName());
        createUserDto.setEmail(registerDto.getEmail());
        createUserDto.setPassword(registerDto.getPassword());

        this.userService.create(createUserDto);
    }
}
