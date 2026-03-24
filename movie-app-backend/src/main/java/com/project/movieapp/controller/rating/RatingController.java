package com.project.movieapp.controller.rating;

import com.project.movieapp.DTO.rating.RatingRequest;
import com.project.movieapp.DTO.rating.RatingResponse;
import com.project.movieapp.service.rating.RatingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/rates")
@RequiredArgsConstructor
public class RatingController {

    private final RatingService ratingService;

    // add or update rate
    @PostMapping
    public ResponseEntity<String> rateMovie(@Valid @RequestBody RatingRequest request) {
        return ResponseEntity.ok(ratingService.rateMovie(request));
    }

    // remove rate
    @DeleteMapping("/{imdbId}")
    public ResponseEntity<Void> deleteRating(@PathVariable String imdbId) {
        ratingService.deleteRating(imdbId);
        return ResponseEntity.noContent().build(); // 204 No Content هو الـ Standard للمسح الناجح
    }

    // get current rate
    @GetMapping("/{imdbId}")
    public ResponseEntity<RatingResponse> getCurrentUserRating(@PathVariable String imdbId) {
        return ResponseEntity.ok(ratingService.getCurrentUserRating(imdbId));
    }

}
