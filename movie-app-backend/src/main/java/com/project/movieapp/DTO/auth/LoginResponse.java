package com.project.movieapp.DTO.auth;

import com.project.movieapp.entity.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {

    private int id;
    private String displayName;
    private Role role;
    private String token;
}
