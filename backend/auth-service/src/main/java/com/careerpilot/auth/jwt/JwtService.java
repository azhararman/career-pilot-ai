package com.careerpilot.auth.jwt;

import org.springframework.security.core.userdetails.UserDetails;

public interface JwtService {
    JwtToken generateAccessToken(UserDetails userDetails);
    String extractUsername(String token);

    boolean isTokenValid(String token, UserDetails userDetails);
}
