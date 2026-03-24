package com.project.movieapp.service.user;

import com.project.movieapp.DTO.user.UpdateUserRequest;
import com.project.movieapp.DTO.user.UpdateUserResponse;
import com.project.movieapp.entity.User;

import java.util.List;

public interface UserService {


    UpdateUserResponse patchUser(int id, UpdateUserRequest request);

    List<User> getAllUsers();

    User getUserById(int id);

    String deleteUser(int id);

    String changeRole(int id, String role);
}
