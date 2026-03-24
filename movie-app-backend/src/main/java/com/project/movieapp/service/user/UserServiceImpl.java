package com.project.movieapp.service.user;

import com.project.movieapp.DTO.user.UpdateUserRequest;
import com.project.movieapp.DTO.user.UpdateUserResponse;
import com.project.movieapp.entity.User;
import com.project.movieapp.entity.enums.Role;
import com.project.movieapp.exception.UserNotFoundException;
import com.project.movieapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UpdateUserResponse patchUser(int id, UpdateUserRequest request) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        if (request.getUsername() != null) {
            user.setUsername(request.getUsername());
        }

        if (request.getDisplayName() != null) {
            user.setDisplayName(request.getDisplayName());
        }

        if (request.getEmail() != null) {
            user.setEmail(request.getEmail());
        }

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }

        User patchedUser = userRepository.save(user);

        return new UpdateUserResponse(
                patchedUser.getId(),
                patchedUser.getUsername(),
                patchedUser.getEmail(),
                patchedUser.getRole().toString(),
                "User Updated successfully"
        );
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getUserById(int id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with id: " + id));
    }

    @Override
    public String deleteUser(int id) {
        if (!userRepository.existsById(id)) {
            throw new UserNotFoundException("User not found");
        }

        userRepository.deleteById(id);

        return "User with id: "+ id +" Deleted successfully";
    }

    @Override
    public String changeRole(int id, String role) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        try {
            user.setRole(Role.valueOf(role.toUpperCase()));
            userRepository.save(user);
            return "User role updated to " + role.toUpperCase() + " successfully";
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid role provided: " + role);
        }
    }

}
