package com.kaif.notes.controller;

import com.kaif.notes.Dto.ApiResponse;
import com.kaif.notes.Dto.AuthRequest;
import com.kaif.notes.entity.User;
import com.kaif.notes.service.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(
            @RequestBody User user,
            HttpServletRequest request) {

        String message = authService.register(user);

        ApiResponse response = ApiResponse.builder()
                .status(HttpStatus.CREATED.value())
                .error(null)
                .message(message)
                .path(request.getRequestURI())
                .data(null)
                .timestamp(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(
            @RequestBody AuthRequest requestBody,
            HttpServletRequest request) {

        String token = authService.login(
                requestBody.getEmail(),
                requestBody.getPassword()
        );

        ApiResponse response = ApiResponse.builder()
                .status(HttpStatus.OK.value())
                .error(null)
                .message("Login successful")
                .path(request.getRequestURI())
                .data(token)
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.ok(response);
    }
}