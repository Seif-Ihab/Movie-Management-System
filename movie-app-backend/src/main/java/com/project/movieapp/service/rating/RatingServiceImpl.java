package com.project.movieapp.service.rating;

import com.project.movieapp.DTO.rating.RatingRequest;
import com.project.movieapp.DTO.rating.RatingResponse;
import com.project.movieapp.entity.Movie;
import com.project.movieapp.entity.MovieRating;
import com.project.movieapp.entity.User;
import com.project.movieapp.exception.MovieNotFoundException;
import com.project.movieapp.exception.RatingNotFoundException;
import com.project.movieapp.exception.UserNotFoundException;
import com.project.movieapp.repository.MovieRepository;
import com.project.movieapp.repository.MovieRatingRepository;
import com.project.movieapp.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RatingServiceImpl implements RatingService {

    private final MovieRatingRepository movieRatingRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + username));
    }

    @Transactional
    @Override
    public String rateMovie(RatingRequest request) {

        User user = getCurrentUser();

        Movie movie = movieRepository.findByImdbId(request.getImdbId())
                .orElseThrow(() -> new MovieNotFoundException("Movie not found in DB"));

        MovieRating rating = movieRatingRepository.findByUserAndMovie(user, movie)
                .orElse(new MovieRating());

        rating.setUser(user);
        rating.setMovie(movie);
        rating.setRating(request.getRating());

        movieRatingRepository.save(rating);
        return "Rating saved successfully";
    }

    @Override
    @Transactional
    public void deleteRating(String imdbId) {
        User user = getCurrentUser();
        Movie movie = movieRepository.findByImdbId(imdbId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found"));

        if (!movieRatingRepository.existsByUserAndMovie(user, movie)) {
            throw new RatingNotFoundException("No rating found to delete");
        }

        movieRatingRepository.deleteByUserAndMovie(user, movie);
    }

    @Override
    public RatingResponse getCurrentUserRating(String imdbId) {
        User user = getCurrentUser();

        return movieRepository.findByImdbId(imdbId)
                .flatMap(movie -> movieRatingRepository.findByUserAndMovie(user, movie))
                .map(r -> new RatingResponse(r.getRating(), true))
                .orElse(new RatingResponse(0, false));
    }
}
