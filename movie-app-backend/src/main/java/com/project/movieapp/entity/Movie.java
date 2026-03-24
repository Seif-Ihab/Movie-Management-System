package com.project.movieapp.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "movies")
public class Movie {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String title;

    private String year;

    @Column(name = "imdb_id", nullable = false, unique = true)
    private String imdbId;

    private String actors;

    private String plot;

    @Column(name = "imdb_rating")
    private String imdbRating;

    private String poster;

    private String type;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<MovieRating> ratings;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
    private List<Favorite> favorites;

}
