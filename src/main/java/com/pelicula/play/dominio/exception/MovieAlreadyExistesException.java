package com.pelicula.play.dominio.exception;

public class MovieAlreadyExistesException extends RuntimeException {
    public MovieAlreadyExistesException(String movieTitle) {
        super("La pelicula " + movieTitle + " ya existe");
    }
}
