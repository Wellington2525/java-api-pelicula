package com.pelicula.play.web.exception;

import com.pelicula.play.dominio.exception.MovieAlreadyExistesException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHadler {
    @ExceptionHandler(MovieAlreadyExistesException.class)
    public ResponseEntity<Error>  handleException(MovieAlreadyExistesException ex){
        Error error = new Error("movie-already-existe", ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}
