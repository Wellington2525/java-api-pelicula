package com.pelicula.play.persistence;

import com.pelicula.play.dominio.dto.MovieDto;
import com.pelicula.play.dominio.dto.UpdateMovieDto;
import com.pelicula.play.dominio.exception.MovieAlreadyExistesException;
import com.pelicula.play.dominio.repository.MovieRepository;
import com.pelicula.play.persistence.entity.MovieEntity;
import com.pelicula.play.persistence.mapper.MovieMapper;
import com.pelicula.play.persistence.crud.CrudMovientity;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public class MovieEntityRepository implements MovieRepository {
    private final CrudMovientity crudMovieEntity;
    private final MovieMapper movieMapper;


    public MovieEntityRepository(CrudMovientity crudMovieEntity, MovieMapper movieMapper) {
        this.crudMovieEntity = crudMovieEntity;
         this.movieMapper = movieMapper;
    }


    @Override
    public List<MovieDto> getAll() {
        return this.movieMapper.toDto(this.crudMovieEntity.findAll());
    }

    @Override
    public MovieDto getById(long id) {


        MovieEntity movieEntity = this.crudMovieEntity.findById(id).orElse(null);
        return this.movieMapper.toDto(movieEntity);
    }

    @Override
    public MovieDto save(MovieDto movieDto) {
        if(this.crudMovieEntity.findFirstByTitulo(movieDto.title())!=null){
            throw  new MovieAlreadyExistesException(movieDto.title());

        }
        MovieEntity movieEntity = this.movieMapper.toEntity(movieDto);
        movieEntity.setEstado("D");
        return this.movieMapper.toDto(this.crudMovieEntity.save(movieEntity));
    }

    @Override
    public MovieDto update(long id, UpdateMovieDto updateMovieDto) {
         MovieEntity movieEntity = this.crudMovieEntity.findById(id).orElse(null);
         if (movieEntity == null) return  null;

         /*movieEntity.setTitulo(updateMovieDto.title());
         movieEntity.setFecha_streno(updateMovieDto.releaseData());
         movieEntity.setClasificacion(BigDecimal.valueOf(updateMovieDto.rating()));*/
        this.movieMapper.updateEntityFromDto(updateMovieDto, movieEntity);

        return this.movieMapper.toDto(this.crudMovieEntity.save(movieEntity));
    }

    public void delete(long id) {
        this.crudMovieEntity.deleteById(id);
    }


}
