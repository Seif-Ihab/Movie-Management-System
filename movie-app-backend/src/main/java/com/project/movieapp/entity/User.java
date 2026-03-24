package com.project.movieapp.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.project.movieapp.entity.enums.Role;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table (name = "users")
public class User {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Column(name = "id")
    private int id;

   @Column(name = "username", unique = true, nullable = false)
    private String username;

   @Column(name = "display_name")
    private String displayName;

   @Column(name = "email", unique = true, nullable = false)
    private String email;

   @Column(name = "password", nullable = false)
    private String password;

   @Enumerated(EnumType.STRING)
   @Column(name = "role")
    private Role role = Role.USER;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<MovieRating> ratings;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Favorite> favorites;

}
