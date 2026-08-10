package com.careerpilot.auth.service;

import com.careerpilot.auth.dto.requestDto.LoginRequest;
import com.careerpilot.auth.dto.requestDto.RefreshTokenRequest;
import com.careerpilot.auth.dto.requestDto.RegisterRequest;
import com.careerpilot.auth.dto.responseDto.LoginResponse;
import com.careerpilot.auth.dto.responseDto.RefreshTokenResponse;
import com.careerpilot.auth.dto.responseDto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
    RefreshTokenResponse refreshToken(
            RefreshTokenRequest request);
}
