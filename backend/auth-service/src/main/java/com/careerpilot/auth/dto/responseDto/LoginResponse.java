package com.careerpilot.auth.dto.responseDto;

public record LoginResponse( String accessToken,

                             String refreshToken,

                             String tokenType,

                             long expiresIn
) {
}
