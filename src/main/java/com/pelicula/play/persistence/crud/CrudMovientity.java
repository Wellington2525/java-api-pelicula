package com.pelicula.play.persistence.crud;

import com.pelicula.play.persistence.entity.MovieEntity;
import org.springframework.data.repository.CrudRepository;

public interface CrudMovientity extends CrudRepository<MovieEntity, Long> {
    MovieEntity findFirstByTitulo(String title);
}
