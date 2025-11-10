package com.pelicula.play.dominio.dto;

import com.pelicula.play.dominio.Genre;

import java.time.LocalDate;

public record UpdateMovieDto(

        String title,
        LocalDate releaseData,
        Double rating


) {

}
