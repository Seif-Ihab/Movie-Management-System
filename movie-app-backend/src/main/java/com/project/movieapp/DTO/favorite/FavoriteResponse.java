package com.project.movieapp.DTO.favorite;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
public class FavoriteResponse {
    String imdbId;
    String message;
}
