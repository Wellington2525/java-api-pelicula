package com.pelicula.play.dominio.dto;

import com.pelicula.play.dominio.Genre;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;

public record MovieDto(
        Long id,
        String title,
        Integer duration,
        Genre genre,
        LocalDate releaseData,
        Double rating,
        String state

) {

}
