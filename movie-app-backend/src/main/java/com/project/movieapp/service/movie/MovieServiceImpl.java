package com.project.movieapp.service.movie;

import com.project.movieapp.DTO.movie.MovieResultDto;
import com.project.movieapp.DTO.movie.MovieResponse;
import com.project.movieapp.DTO.movie.OmdbMovieDTO;
import com.project.movieapp.DTO.movie.TitleYearRequest;
import com.project.movieapp.entity.Movie;
import com.project.movieapp.entity.User;
import com.project.movieapp.exception.MovieNotFoundException;
import com.project.movieapp.integration.OmdbClient;
import com.project.movieapp.repository.FavoriteRepository;
import com.project.movieapp.repository.MovieRepository;
import com.project.movieapp.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService{

    private final MovieRepository movieRepository;
    private final OmdbClient omdbClient;
    private final FavoriteRepository favoriteRepository;
    private final UserRepository userRepository;


    // get the current user
    private Optional<User> getAuthenticatedUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null || !auth.isAuthenticated() || "anonymousUser".equals(auth.getPrincipal())) {
            return Optional.empty();
        }
        return userRepository.findByUsername(auth.getName());
    }

    // convert Movie to MovieResponse
    private MovieResponse mapToMovieResponse(Movie movie, Set<String> favoriteImdbIds) {
        return new MovieResponse(
                movie.getId(),
                movie.getTitle(),
                movie.getYear(),
                movie.getImdbId(),
                movie.getActors(),
                movie.getPlot(),
                movie.getImdbRating(),
                movie.getPoster(),
                movie.getType(),
                favoriteImdbIds.contains(movie.getImdbId()) // تشيك سريع من الـ Set
        );
    }

    // get favorites IDs
    private Set<String> getFavoriteImdbIds(Optional<User> user) {
        return user.map(u -> new HashSet<>(favoriteRepository.findFavoriteIdsByUser(u)))
                .orElse(new HashSet<>());
    }

    @Override
    public MovieResponse getMovieByImdb(String imdbId) {
        Movie movie = movieRepository.findByImdbId(imdbId)
                .orElseThrow(() -> new MovieNotFoundException("Movie not found in DB: " + imdbId));

        Optional<User> currentUser = getAuthenticatedUser();

        Set<String> favorites = getFavoriteImdbIds(currentUser);

        return mapToMovieResponse(movie, favorites);
    }

    @Override
    public Page<MovieResponse> getMoviesByTitleOrYear(String title, String year, Pageable pageable) {

        Page<Movie> movies;

        if (title != null && !title.isBlank()) {

            movies = movieRepository.findByTitleContainingIgnoreCase(
                    title.trim(), pageable
            );

        } else if (year != null && !year.isBlank()) {

            movies = movieRepository.findByYear(
                    year.trim(), pageable
            );

        } else {
            throw new RuntimeException("Please provide title or year");
        }

        Optional<User> currentUser = getAuthenticatedUser();
        Set<String> favorites = getFavoriteImdbIds(currentUser);

        return movies.map(movie -> mapToMovieResponse(movie, favorites));
    }

    @Override
    @Transactional
    public MovieResultDto addMoviesByImdb(List<String> imdbIds) {

        MovieResultDto result = new MovieResultDto();

        for(String imdbId : imdbIds){

            if(movieRepository.existsByImdbId(imdbId)){
                result.getSkippedMovies().add(imdbId + "(Already in DB)");
                continue;
            }

            OmdbMovieDTO movieData = omdbClient.getMovieByImdbId(imdbId);

            if(movieData == null || "False".equalsIgnoreCase(movieData.getResponse())) {
                result.getSkippedMovies().add(imdbId + " (Not found in OMDB)");
                continue;
            }

            Movie movie = Movie.builder() // استخدم الـ Builder لو موجود في الـ Entity بيبقى أشيك
                    .title(movieData.getTitle())
                    .year(movieData.getYear())
                    .imdbId(movieData.getImdbId())
                    .actors(movieData.getActors())
                    .plot(movieData.getPlot())
                    .imdbRating(movieData.getImdbRating())
                    .poster(movieData.getPoster())
                    .type(movieData.getType())
                    .build();

            movieRepository.save(movie);
            result.getAddedMovies().add(movieData.getTitle());
        }
        return result;
    }

    @Override
    @Transactional
    public MovieResultDto addMoviesByTitle(List<TitleYearRequest> requests) {

        MovieResultDto result = new MovieResultDto();

        for(TitleYearRequest request : requests){

            OmdbMovieDTO movieData = omdbClient.getMovieByTitleAndYear(
                    request.getTitle(),
                    request.getYear()
            );

            if(movieData == null || "False".equalsIgnoreCase(movieData.getResponse())) {
                result.getSkippedMovies().add(request.getTitle() + " (Not found in OMDB)");
                continue;
            }

            String imdbId = movieData.getImdbId();

            if(movieRepository.existsByImdbId(imdbId)){
                result.getSkippedMovies().add(movieData.getTitle() + " (Already exists)");
                continue;
            }

            Movie movie = Movie.builder()
                    .title(movieData.getTitle())
                    .year(movieData.getYear())
                    .imdbId(movieData.getImdbId())
                    .actors(movieData.getActors())
                    .plot(movieData.getPlot())
                    .imdbRating(movieData.getImdbRating())
                    .poster(movieData.getPoster())
                    .type(movieData.getType())
                    .build();

            movieRepository.save(movie);
            result.getAddedMovies().add(movieData.getTitle());
        }
        return result;
    }

    @Override
    @Transactional
    public String deleteMovies(List<String> imdbIds) {

        for(String imdbId : imdbIds){

            if(!movieRepository.existsByImdbId(imdbId)){
                throw new MovieNotFoundException("Movie not found: " + imdbId);
            }

            movieRepository.deleteByImdbId(imdbId);
        }
        return "Movie deleted successfully";
    }

    @Override
    public OmdbMovieDTO getMovieDetails(String imdbId) {
        OmdbMovieDTO response = omdbClient.getMovieByImdbId(imdbId);

        if (response == null || "False".equalsIgnoreCase(response.getResponse())) {
            throw new MovieNotFoundException("Movie not found in OMDB");
        }

        movieRepository.findByImdbId(imdbId)
                .ifPresent(movie -> response.setId(movie.getId()));

        return response;
    }

    @Override
    public Page<MovieResponse> getMoviesPaginated(Pageable pageable) {

        Optional<User> currentUser = getAuthenticatedUser();

        Set<String> favorites = getFavoriteImdbIds(currentUser);

        return movieRepository.findAll(pageable)
                .map(movie -> mapToMovieResponse(movie, favorites));
    }

}
