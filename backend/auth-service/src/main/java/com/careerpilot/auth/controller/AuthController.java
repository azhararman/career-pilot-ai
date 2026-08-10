package com.careerpilot.auth.controller;

import com.careerpilot.auth.dto.requestDto.LoginRequest;
import com.careerpilot.auth.dto.requestDto.RefreshTokenRequest;
import com.careerpilot.auth.dto.requestDto.RegisterRequest;
import com.careerpilot.auth.dto.responseDto.LoginResponse;
import com.careerpilot.auth.dto.responseDto.RefreshTokenResponse;
import com.careerpilot.auth.dto.responseDto.RegisterResponse;
import com.careerpilot.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService=authService;
    }
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse registerUser(@Valid @RequestBody RegisterRequest registerRequest){
        return authService.register(registerRequest);
    }
    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    public LoginResponse login(
            @Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }
    @PostMapping("/refresh")
    @ResponseStatus(HttpStatus.OK)
    public RefreshTokenResponse refreshToken(
            @Valid @RequestBody RefreshTokenRequest request) {

        return authService.refreshToken(request);
    }
}
