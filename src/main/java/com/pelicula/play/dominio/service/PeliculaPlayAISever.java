package com.pelicula.play.dominio.service;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;

@AiService
public interface PeliculaPlayAISever {
    @UserMessage("""
            Genera un saludo de bienvenida a la plataforma de gestion de pelicula PLAYS, 
            USA MENO DE 120 caracteres y hazlo con el estilo de Platzi
            
            """)
    String generateGreetion();
     @SystemMessage("""
             Eres un experto en cine que recomienda pelicula personalizada segun los autores del usuario.
             Debes recomendar maximo 3 peliculas.
             No incluyas pelicula que esten por fuera de la plataforma PeliculaPlay.
             
             """)
    String generateMoviesSuggestion(@UserMessage String userMessage);
}
