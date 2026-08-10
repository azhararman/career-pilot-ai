package com.careerpilot.auth.exception.security;

import com.careerpilot.auth.exception.ErrorMessages;

public class RefreshTokenNotFoundException  extends RuntimeException{
    public RefreshTokenNotFoundException() {
        super(ErrorMessages.REFRESH_TOKEN_NOT_FOUND);
    }
}
