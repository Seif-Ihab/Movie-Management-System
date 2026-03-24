package com.project.movieapp.controller.favorite;


import com.project.movieapp.DTO.favorite.FavoriteResponse;
import com.project.movieapp.DTO.movie.MovieResponse;
import com.project.movieapp.service.favorite.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/favorites")
@RequiredArgsConstructor
public class FavoriteController {

    private final FavoriteService favoriteService;

    // add to favorite
    @PostMapping("/{imdbId}")
    public ResponseEntity<FavoriteResponse> addFavorite(@PathVariable String imdbId) {
        return ResponseEntity.ok(favoriteService.addFavorite(imdbId));
    }

    // remove from favorite
    @DeleteMapping("/{imdbId}")
    public ResponseEntity<FavoriteResponse> removeFavorite(@PathVariable String imdbId) {
        return ResponseEntity.ok(favoriteService.removeFavorite(imdbId));
    }

    // get all favourites
    @GetMapping
    public ResponseEntity<Page<MovieResponse>> getFavorites(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(favoriteService.getUserFavorites(pageable));
    }
}
