package com.project.movieapp.repository;

import com.project.movieapp.entity.Movie;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MovieRepository extends JpaRepository<Movie, Integer> {

    Optional<Movie> findByImdbId(String imdbId);

    boolean existsByImdbId(String imdbId);

    void deleteByImdbId(String imdbId);

    Page<Movie> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    Page<Movie> findByYear(String year, Pageable pageable);
}
