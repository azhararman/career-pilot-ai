package com.careerpilot.auth.exception;

public final class ErrorMessages {

    private ErrorMessages(){}

    public static final String USER_ALREADY_EXISTS =
            "User already exists.";

    public static final String USER_NOT_FOUND =
            "User not found.";

    public static final String USER_ALREADY_REGISTERED =
            "User is already registered.";

    public static final String INVALID_CREDENTIALS =
            "Invalid email or password.";

    public static final String VALIDATION_FAILED =
            "Validation failed.";

    public static final String INTERNAL_SERVER_ERROR =
            "Something went wrong. Please try again later.";
    public static final String REFRESH_TOKEN_NOT_FOUND =
            "Refresh token not found.";
    public static final String REFRESH_TOKEN_EXPIRED=
            "Refresh token expired.";
    public static final String REFRESH_TOKEN_REVOKED=
            "\"Refresh token has been revoked. Please login again.\";.";
}
