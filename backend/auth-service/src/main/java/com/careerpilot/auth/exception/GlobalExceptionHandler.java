package com.careerpilot.auth.exception;

import com.careerpilot.auth.dto.responseDto.ApiErrorResponse;
import com.careerpilot.auth.enums.ErrorCode;
import com.careerpilot.auth.exception.security.RefreshTokenExpiredException;
import com.careerpilot.auth.exception.security.RefreshTokenNotFoundException;
import com.careerpilot.auth.exception.security.RefreshTokenRevokedException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.MethodArgumentNotValidException;
import java.time.Instant;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(UserAlreadyExistsException.class)
    public ApiErrorResponse handleUserAlreadyExistsException(
            UserAlreadyExistsException ex,
            HttpServletRequest request) {

        return new ApiErrorResponse(
                Instant.now(),
                HttpStatus.CONFLICT.value(),
                ErrorCode.USER_ALREADY_EXISTS.name(),
                ex.getMessage(),
                request.getRequestURI(),
                Collections.emptyMap()
        );
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse handleValidationException(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        Map<String, String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        FieldError::getDefaultMessage,
                        (existing, replacement) -> existing));

        return new ApiErrorResponse(
                Instant.now(),
                HttpStatus.BAD_REQUEST.value(),
                ErrorCode.VALIDATION_ERROR.name(),
                ErrorMessages.VALIDATION_FAILED,
                request.getRequestURI(),
                errors
        );
    }
    @ExceptionHandler(RefreshTokenNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handleRefreshTokenNotFound(
            RefreshTokenNotFoundException ex,
            HttpServletRequest request) {

        return new ApiErrorResponse(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                ErrorCode.REFRESH_TOKEN_NOT_FOUND.name(),
                ex.getMessage(),
                request.getRequestURI(),
                Collections.emptyMap()
        );
    }
    @ExceptionHandler(RefreshTokenExpiredException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ApiErrorResponse handleRefreshTokenExpiredException(
            RefreshTokenExpiredException ex,
            HttpServletRequest request) {

        return new ApiErrorResponse(
                Instant.now(),
                HttpStatus.UNAUTHORIZED.value(),
                ErrorCode.REFRESH_TOKEN_EXPIRED.name(),
                ex.getMessage(),
                request.getRequestURI(),
                Collections.emptyMap()
        );
    }
    @ExceptionHandler(RefreshTokenRevokedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ApiErrorResponse handleRefreshTokenRevokedException(
            RefreshTokenRevokedException ex,
            HttpServletRequest request) {

        return new ApiErrorResponse(
                Instant.now(),
                HttpStatus.UNAUTHORIZED.value(),
                ErrorCode.REFRESH_TOKEN_REVOKED.name(),
                ex.getMessage(),
                request.getRequestURI(),
                Collections.emptyMap()
        );
    }

}
