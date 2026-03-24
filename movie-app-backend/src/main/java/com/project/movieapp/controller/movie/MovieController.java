package com.project.movieapp.controller.movie;

import com.project.movieapp.DTO.movie.MovieResponse;
import com.project.movieapp.DTO.movie.MovieResultDto;
import com.project.movieapp.DTO.movie.OmdbMovieDTO;
import com.project.movieapp.DTO.movie.TitleYearRequest;
import com.project.movieapp.service.movie.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController
@RequestMapping("/api/movies")
@RequiredArgsConstructor
public class MovieController {

    private final MovieService movieService;

    // show all movies in database with pagination
    @GetMapping
    public ResponseEntity<Page<MovieResponse>> getAllMovies(Pageable pageable) {
        return ResponseEntity.ok(movieService.getMoviesPaginated(pageable));
    }

    // get details of movie
    @GetMapping("/{imdbId}")
    public ResponseEntity<OmdbMovieDTO> getMovieDetails(@PathVariable String imdbId) {
        return ResponseEntity.ok(movieService.getMovieDetails(imdbId));
    }

    // user search for movie by title or year
    @GetMapping("/user/search")
    public ResponseEntity<Page<MovieResponse>> searchMovies(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String year,
            Pageable pageable) {
        return ResponseEntity.ok(movieService.getMoviesByTitleOrYear(title, year, pageable));
    }

    // user search for movie by imdb id
    @GetMapping("/user/{imdbId}")
    public ResponseEntity<MovieResponse> getMovieFromDb(@PathVariable String imdbId) {
        return ResponseEntity.ok(movieService.getMovieByImdb(imdbId));
    }


    // admin add one or more movies to database by imdb id
    @PostMapping("/admin/imdb")
    public ResponseEntity<MovieResultDto> importByIds(@RequestBody List<String> imdbIds) {
        return ResponseEntity.ok(movieService.addMoviesByImdb(imdbIds));
    }

    // admin add one or more movies to database by title
    @PostMapping("/admin/title")
    public ResponseEntity<MovieResultDto> importByTitles(@RequestBody List<TitleYearRequest> requests) {
        return ResponseEntity.ok(movieService.addMoviesByTitle(requests));
    }

    // admin delete one or more movies from database
    @DeleteMapping("/admin")
    public ResponseEntity<String> deleteMovies(@RequestBody List<String> imdbIds) {
        return ResponseEntity.ok(movieService.deleteMovies(imdbIds));
    }

}
