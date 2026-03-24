package com.project.movieapp.service.movie;

import com.project.movieapp.DTO.movie.MovieResultDto;
import com.project.movieapp.DTO.movie.MovieResponse;
import com.project.movieapp.DTO.movie.OmdbMovieDTO;
import com.project.movieapp.DTO.movie.TitleYearRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.List;

public interface MovieService {

    MovieResponse getMovieByImdb(String imdbId);
    Page<MovieResponse> getMoviesByTitleOrYear(String title, String year, Pageable pageable);

    MovieResultDto addMoviesByImdb(List<String> imdbIds);
    MovieResultDto addMoviesByTitle(List<TitleYearRequest> requests);
    String deleteMovies(List<String> imdbIds);

    OmdbMovieDTO getMovieDetails(String imdbId);

    Page<MovieResponse> getMoviesPaginated(Pageable pageable);
}
