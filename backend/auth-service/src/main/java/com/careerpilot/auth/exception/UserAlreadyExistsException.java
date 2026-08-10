package com.careerpilot.auth.exception;

public class UserAlreadyExistsException extends RuntimeException {
    public UserAlreadyExistsException(String email) {
        super(String.format("%s : %s",
                ErrorMessages.USER_ALREADY_EXISTS,
                email));
    }
}
