package com.kaif.notes.core.errors;

import com.kaif.notes.Dto.ApiResponse;
import com.kaif.notes.core.errors.exceptions.BadResquestException;
import com.kaif.notes.core.errors.exceptions.ResourceNotFoundException;
import com.kaif.notes.core.errors.exceptions.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Objects;

@RestControllerAdvice
public class GlobalExceptions {

    private ApiResponse buildResponse(
            HttpStatus status,
            String error,
            String message,
            HttpServletRequest request) {

        return ApiResponse.builder()
                .status(status.value())
                .error(error)
                .message(message)
                .path(request.getRequestURI())
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();
    }

    // 1️⃣ Resource Not Found
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponse> handleNotFound(
            ResourceNotFoundException ex,
            HttpServletRequest request) {

        return new ResponseEntity<>(
                buildResponse(HttpStatus.NOT_FOUND, "Not Found", ex.getMessage(), request),
                HttpStatus.NOT_FOUND
        );
    }

    // 2️⃣ Bad Request
    @ExceptionHandler(BadResquestException.class)
    public ResponseEntity<ApiResponse> handleBadRequest(
            BadResquestException ex,
            HttpServletRequest request) {

        return new ResponseEntity<>(
                buildResponse(HttpStatus.BAD_REQUEST, "Bad Request", ex.getMessage(), request),
                HttpStatus.BAD_REQUEST
        );
    }

    // 3️⃣ Unauthorized
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ApiResponse> handleUnauthorized(
            UnauthorizedException ex,
            HttpServletRequest request) {

        return new ResponseEntity<>(
                buildResponse(HttpStatus.UNAUTHORIZED, "Unauthorized", ex.getMessage(), request),
                HttpStatus.UNAUTHORIZED
        );
    }

    // 4️⃣ Validation Errors (@Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse> handleValidation(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        String message = Objects.requireNonNull(
                ex.getBindingResult().getFieldError()
        ).getDefaultMessage();

        return new ResponseEntity<>(
                buildResponse(HttpStatus.BAD_REQUEST, "Validation Error", message, request),
                HttpStatus.BAD_REQUEST
        );
    }

    // 5️⃣ Generic Exception (Fallback)
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse> handleGeneric(
            Exception ex,
            HttpServletRequest request) {

        return new ResponseEntity<>(
                buildResponse(HttpStatus.INTERNAL_SERVER_ERROR,
                        "Internal Server Error",
                        ex.getMessage(),
                        request),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}