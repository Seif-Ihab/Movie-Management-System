package com.project.movieapp.DTO.movie;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class MovieResponse {

    private Integer id;
    private String title;
    private String year;
    private String imdbId;
    private String actors;
    private String plot;
    private String imdbRating;
    private String poster;
    private String type;
    private boolean favorite = false;

}
