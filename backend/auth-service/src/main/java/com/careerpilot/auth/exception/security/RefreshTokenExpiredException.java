package com.careerpilot.auth.exception.security;

import com.careerpilot.auth.exception.ErrorMessages;

public class RefreshTokenExpiredException  extends RuntimeException{
    public RefreshTokenExpiredException() {
        super(ErrorMessages.REFRESH_TOKEN_EXPIRED);
    }
}
