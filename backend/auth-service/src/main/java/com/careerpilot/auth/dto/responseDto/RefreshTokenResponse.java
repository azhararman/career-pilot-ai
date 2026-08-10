package com.careerpilot.auth.dto.responseDto;

import com.careerpilot.auth.jwt.JwtToken;

public record RefreshTokenResponse(

        String accessToken,

        String refreshToken,

        String tokenType,

        long expiresIn

) {
}
