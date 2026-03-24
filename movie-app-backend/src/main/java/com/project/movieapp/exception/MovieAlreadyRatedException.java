package com.project.movieapp.exception;

public class MovieAlreadyRatedException extends RuntimeException{
    public MovieAlreadyRatedException(String message) {
        super(message);
    }
}
