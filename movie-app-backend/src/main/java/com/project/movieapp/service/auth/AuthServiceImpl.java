package com.project.movieapp.service.auth;

import com.project.movieapp.DTO.auth.LoginRequest;
import com.project.movieapp.DTO.auth.LoginResponse;
import com.project.movieapp.DTO.auth.RegisterRequest;
import com.project.movieapp.DTO.auth.RegisterResponse;
import com.project.movieapp.entity.User;
import com.project.movieapp.entity.enums.Role;
import com.project.movieapp.exception.EmailAlreadyExistsException;
import com.project.movieapp.exception.InvalidCredentialsException;
import com.project.movieapp.exception.UsernameAlreadyExistsException;
import com.project.movieapp.repository.UserRepository;
import com.project.movieapp.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public RegisterResponse register(RegisterRequest request) {

        if(userRepository.existsByUsername(request.getUsername())){
            throw new UsernameAlreadyExistsException("Username already exists");
        }

        if(userRepository.existsByEmail(request.getEmail())){
            throw new EmailAlreadyExistsException("Email already exists");
        }

        User user = new User();

        user.setUsername(request.getUsername());
        user.setDisplayName(request.getDisplayName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getUsername(),
                savedUser.getEmail(),
                "User registered successfully"
        );
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid username or password"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new InvalidCredentialsException("Invalid username or password");
        }

        String token = jwtService.generateToken(user.getUsername());
        return  new LoginResponse(
                user.getId(),
                user.getDisplayName(),
                user.getRole(),
                token
        );
    }

}

