package com.careerpilot.auth.exception.security;

import com.careerpilot.auth.exception.ErrorMessages;

public class RefreshTokenRevokedException  extends RuntimeException{
    public RefreshTokenRevokedException() {
        super(ErrorMessages.REFRESH_TOKEN_REVOKED);
    }
}
