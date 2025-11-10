package com.pelicula.play.persistence.mapper;

import com.pelicula.play.dominio.Genre;
import org.mapstruct.Named;

@Named("stringToGenre")
public class GenreMapper {
    public static Genre stringToGenre(String genero){
        if (genero == null) return null;
        return switch (genero.toUpperCase()){
            case "ACTION" -> Genre.Action;
            case "COMEDY" -> Genre.Comedy;
            case "FANTASY" -> Genre.Fantasy;
            case "HORROR" -> Genre.Horror;
            case "DRAMA" -> Genre.Drama;
            case "CIENCIA_FICCION" -> Genre.SciFi;
            case "ANIMADA" -> Genre.Animated;
            default -> null;

        };
    }
    @Named("genreToString")
    public  static String genreToString(Genre genre){
        if (genre == null) return null;
        return switch (genre){
            case Action -> "Action";
            case Comedy -> "Comedy";
            case Fantasy -> "Fantasy";
            case Horror-> "Horror";
            case Drama -> "Drama";
            case SciFi -> "SciFi";
            case Animated -> "Animated";


        };


    }

}



