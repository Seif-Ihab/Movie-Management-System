package com.project.movieapp.controller.user;

import com.project.movieapp.DTO.stats.StatsResponse;
import com.project.movieapp.DTO.user.UpdateUserRequest;
import com.project.movieapp.DTO.user.UpdateUserResponse;
import com.project.movieapp.entity.User;
import com.project.movieapp.repository.MovieRatingRepository;
import com.project.movieapp.repository.MovieRepository;
import com.project.movieapp.repository.UserRepository;
import com.project.movieapp.service.user.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;
    private final MovieRatingRepository movieRatingRepository;

    // get all users
    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    // get specific user
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        return userService.getUserById(id);
    }

    // update info of user
    @PatchMapping("/{id}")
    public UpdateUserResponse patchUser(@PathVariable int id,
                          @Valid @RequestBody UpdateUserRequest request) {
        return userService.patchUser(id, request);
    }

    // delete user
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        return userService.deleteUser(id);
    }

    // change role of user
    @PutMapping("/{id}/role")
    public String changeRole(@PathVariable int id, @RequestParam String role) {
        return userService.changeRole(id, role);
    }

    @GetMapping("/stats")
    public ResponseEntity<StatsResponse> getStats() {
        long users = userRepository.count();
        long movies = movieRepository.count();
        long reviews = movieRatingRepository.count();
        long newToday = 0;

        return ResponseEntity.ok(new StatsResponse(users, movies, reviews, newToday));
    }
}
