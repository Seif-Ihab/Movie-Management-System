package com.project.movieapp.service.auth;

import com.project.movieapp.DTO.auth.LoginRequest;
import com.project.movieapp.DTO.auth.LoginResponse;
import com.project.movieapp.DTO.auth.RegisterRequest;
import com.project.movieapp.DTO.auth.RegisterResponse;

public interface AuthService {

    RegisterResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);
}
