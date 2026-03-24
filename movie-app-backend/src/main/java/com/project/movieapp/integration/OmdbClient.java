package com.project.movieapp.integration;

import com.project.movieapp.DTO.movie.OmdbMovieDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class OmdbClient {

    @Value("${omdb.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate = new RestTemplate();

    public OmdbMovieDTO getMovieByImdbId(String imdbId){

        String url = "http://www.omdbapi.com/?i={imdbId}&apikey={apiKey}";

        return restTemplate.getForObject(url, OmdbMovieDTO.class, imdbId,  apiKey);
    }

    public OmdbMovieDTO getMovieByTitleAndYear(String title, String year){

        String url = "http://www.omdbapi.com/?t={title}&y={year}&apikey={apiKey}";

        return restTemplate.getForObject(url, OmdbMovieDTO.class,  title, year, apiKey);
    }

}
