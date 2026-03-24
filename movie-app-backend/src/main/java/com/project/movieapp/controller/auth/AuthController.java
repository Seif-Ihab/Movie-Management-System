package com.project.movieapp.controller.auth;

import com.project.movieapp.DTO.auth.LoginRequest;
import com.project.movieapp.DTO.auth.LoginResponse;
import com.project.movieapp.DTO.auth.RegisterRequest;
import com.project.movieapp.DTO.auth.RegisterResponse;
import com.project.movieapp.entity.User;
import com.project.movieapp.service.auth.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // Add user to database
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request);
    }

    // get user from database
    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

}
