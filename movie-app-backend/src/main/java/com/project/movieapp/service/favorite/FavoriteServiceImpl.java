package com.project.movieapp.service.favorite;

import com.project.movieapp.DTO.favorite.FavoriteResponse;
import com.project.movieapp.DTO.movie.MovieResponse;
import com.project.movieapp.entity.Favorite;
import com.project.movieapp.entity.Movie;
import com.project.movieapp.entity.User;
import com.project.movieapp.exception.MovieNotFoundException;
import com.project.movieapp.exception.UserNotFoundException;
import com.project.movieapp.repository.FavoriteRepository;
import com.project.movieapp.repository.MovieRepository;
import com.project.movieapp.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService{

    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;
    private final MovieRepository movieRepository;

    // get current user
    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
    }

    @Transactional
    @Override
    public FavoriteResponse addFavorite(String imdbId) {

        User user = getCurrentUser();

        Movie movie = movieRepository.findByImdbId(imdbId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found in DB: " + imdbId));

        if (favoriteRepository.existsByUserAndMovie(user, movie)) {
            return new FavoriteResponse(imdbId, "Movie is already in your favorites");
        }

        Favorite favorite = new Favorite();
        favorite.setUser(user);
        favorite.setMovie(movie);

        favoriteRepository.save(favorite);

        return  new FavoriteResponse(imdbId, "Movie added to favorites");
    }

    @Override
    @Transactional
    public FavoriteResponse removeFavorite(String imdbId) {
        User user = getCurrentUser();

        Movie movie = movieRepository.findByImdbId(imdbId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found in DB"));

        if (!favoriteRepository.existsByUserAndMovie(user, movie)) {
            return new FavoriteResponse(imdbId, "Movie not found in your favorites");
        }

        favoriteRepository.deleteByUserAndMovie(user, movie);
        return  new FavoriteResponse(imdbId, "Movie removed from favorites");
    }

    @Override
    public Page<MovieResponse> getUserFavorites(Pageable pageable) {

        User user = getCurrentUser();

        return favoriteRepository.findByUser(user, pageable)
                .map(favorite -> {
                    Movie m = favorite.getMovie();
                    return new MovieResponse(
                            m.getId(),
                            m.getTitle(),
                            m.getYear(),
                            m.getImdbId(),
                            m.getActors(),
                            m.getPlot(),
                            m.getImdbRating(),
                            m.getPoster(),
                            m.getType(),
                            true // دايماً true لأننا في صفحة المفضلات
                    );
                });
    }

    @Override
    public List<String> getMyFavoriteIds() {
        User user = getCurrentUser();
        return favoriteRepository.findFavoriteIdsByUser(user);
    }
}
