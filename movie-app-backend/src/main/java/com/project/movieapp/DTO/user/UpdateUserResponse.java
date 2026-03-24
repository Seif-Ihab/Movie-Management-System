package com.project.movieapp.DTO.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateUserResponse {

    private int id;
    private String username;
    private String email;
    private String role;
    private String message;
}
