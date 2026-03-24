package com.project.movieapp.repository;

import com.project.movieapp.entity.Movie;
import com.project.movieapp.entity.MovieRating;
import com.project.movieapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MovieRatingRepository extends JpaRepository<MovieRating, Integer> {

    Optional<MovieRating> findByUserAndMovie(User user, Movie movie);

    boolean existsByUserAndMovie(User user, Movie movie);

    void deleteByUserAndMovie(User user, Movie movie);

}
