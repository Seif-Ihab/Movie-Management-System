package com.project.movieapp.DTO.movie;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class MovieResultDto {

    private List<String> addedMovies = new ArrayList<>();
    private List<String> skippedMovies = new ArrayList<>();
}
