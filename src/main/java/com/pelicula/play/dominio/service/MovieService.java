package com.pelicula.play.dominio.service;

import com.pelicula.play.dominio.dto.MovieDto;
import com.pelicula.play.dominio.dto.UpdateMovieDto;
import com.pelicula.play.dominio.repository.MovieRepository;
import dev.langchain4j.agent.tool.Tool;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService(MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }
    /// Este mapeo no sirve para que la IA busque dentro de todo el registro de la base de datos
    @Tool("Busca todas las pelicula que existan dentro de la plataforma")
    public List<MovieDto> getAll(){
        return  this.movieRepository.getAll();
    }

    public  MovieDto getById(long id){
        return this.movieRepository.getById(id);
    }
    public MovieDto add(MovieDto movieDto){
        return  this.movieRepository.save(movieDto);
    }

    public MovieDto update(long id, UpdateMovieDto updateMovieDto){
        return this.movieRepository.update(id, updateMovieDto);
    }

    public void delete(long id){
        this.movieRepository.delete(id);
    }


}
