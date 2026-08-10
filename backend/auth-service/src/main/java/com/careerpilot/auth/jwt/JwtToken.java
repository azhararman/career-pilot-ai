package com.careerpilot.auth.jwt;

public record JwtToken(String accessToken,

                       long expiresIn) {
}
