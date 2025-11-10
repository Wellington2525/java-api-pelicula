package com.pelicula.play.web.contoller;

import com.pelicula.play.dominio.dto.ErrorResponse;
import com.pelicula.play.dominio.dto.MovieDto;
import com.pelicula.play.dominio.dto.SuggestRequestDto;
import com.pelicula.play.dominio.dto.UpdateMovieDto;
import com.pelicula.play.dominio.service.MovieService;
import com.pelicula.play.dominio.service.PeliculaPlayAISever;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerMapping;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operations about movie Pelicula-play")
public class MovieController {
    private final MovieService movieService;
    private final HandlerMapping resourceHandlerMapping;
    private final PeliculaPlayAISever aiSever;

    public MovieController(MovieService movieService, HandlerMapping resourceHandlerMapping, PeliculaPlayAISever aiSever) {
        this.movieService = movieService;
        this.resourceHandlerMapping = resourceHandlerMapping;
        this.aiSever = aiSever;
    }

    @GetMapping
    @Operation(
            summary = "Obtener todas las pelicula",
            description = "detalle de cada pelicula"
    )
    public ResponseEntity<List<MovieDto>> getAll() {

        return ResponseEntity.ok(this.movieService.getAll());

    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Obtener una pelicula por su identificador",
            description = "Retorna la pelicula que coincida con el indentificador enviado."
    )
    public ResponseEntity<MovieDto> getById(@PathVariable long id) {
        MovieDto movieDto = this.movieService.getById(id);
        if (movieDto == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(movieDto);
    }
    //Metodo para la peticion AI
    @PostMapping("/suggest")
    public ResponseEntity<String> generateMoviesSuggerstion(@RequestBody SuggestRequestDto suggestRequestDto){
             return  ResponseEntity.ok(this.aiSever.generateMoviesSuggestion(suggestRequestDto.userPreferences()));
    }

    @PostMapping
    public ResponseEntity<?> add(@RequestBody MovieDto movieDto) {

            MovieDto movieDtoResponse = this.movieService.add(movieDto);
            return ResponseEntity.status(HttpStatus.CREATED).body(movieDtoResponse);


    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody UpdateMovieDto updatedMovieDto) {

            return  ResponseEntity.ok(this.movieService.update(id, updatedMovieDto));


    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        this.movieService.delete(id);
        return ResponseEntity.ok().build();
    }


}