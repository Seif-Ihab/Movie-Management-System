package com.project.movieapp.DTO.stats;

public record StatsResponse(
        long totalUsers,
        long totalMovies,
        long totalReviews,
        long newToday
) {}
