package com.project.movieapp.service.favorite;

import com.project.movieapp.DTO.favorite.FavoriteResponse;
import com.project.movieapp.DTO.movie.MovieResponse;
import com.project.movieapp.entity.Favorite;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface FavoriteService {

    FavoriteResponse addFavorite(String imdbId);

    FavoriteResponse removeFavorite(String imdbId);

    Page<MovieResponse> getUserFavorites(Pageable pageable);

    List<String> getMyFavoriteIds();
}
