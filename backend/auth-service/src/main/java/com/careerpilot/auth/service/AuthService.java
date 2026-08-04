package com.careerpilot.auth.service;

import com.careerpilot.auth.dto.requestDto.RegisterRequest;
import com.careerpilot.auth.dto.responseDto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest request);
}
