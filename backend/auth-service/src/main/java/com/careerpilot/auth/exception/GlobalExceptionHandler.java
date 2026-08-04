package com.careerpilot.auth.exception;

import com.careerpilot.auth.dto.responseDto.ApiErrorResponse;
import com.careerpilot.auth.enums.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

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
                request.getRequestURI()
        );
    }
}
