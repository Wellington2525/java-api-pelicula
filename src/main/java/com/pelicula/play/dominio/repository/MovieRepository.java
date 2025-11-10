package com.pelicula.play.dominio.repository;

import com.pelicula.play.dominio.dto.MovieDto;
import com.pelicula.play.dominio.dto.UpdateMovieDto;
import com.pelicula.play.persistence.entity.MovieEntity;

import java.util.List;
///nunca olvidarse del repository por que a qui es el enlace del poder
public interface MovieRepository  {
    List<MovieDto > getAll();
    MovieDto getById(long id);
    MovieDto save(MovieDto movieDto);
    MovieDto update(long id, UpdateMovieDto updateMovieDto);
    void delete(long id);


}
