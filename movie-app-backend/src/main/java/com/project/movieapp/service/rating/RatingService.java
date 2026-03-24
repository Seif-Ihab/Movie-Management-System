package com.project.movieapp.service.rating;

import com.project.movieapp.DTO.rating.RatingRequest;
import com.project.movieapp.DTO.rating.RatingResponse;


public interface RatingService {

    String rateMovie(RatingRequest request);

    void deleteRating(String imdbId);

    RatingResponse getCurrentUserRating(String imdbId);

}
