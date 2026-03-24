package com.project.movieapp.repository;

import com.project.movieapp.entity.Favorite;
import com.project.movieapp.entity.Movie;
import com.project.movieapp.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, Integer> {

    boolean existsByUserAndMovie(User user, Movie movie);

    void deleteByUserAndMovie(User user, Movie movie);

    Page<Favorite> findByUser(User user, Pageable pageable);

    @Query("SELECT f.movie.imdbId FROM Favorite f WHERE f.user = :user")
    List<String> findFavoriteIdsByUser(User user);
}
