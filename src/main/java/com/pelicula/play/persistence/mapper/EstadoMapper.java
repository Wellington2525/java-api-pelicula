package com.pelicula.play.persistence.mapper;

import com.pelicula.play.dominio.estados;
import org.mapstruct.Named;

@Named("StringToEstado")
public class EstadoMapper {
    public static estados StringToEstado(String est){
        if(est == null) return null;
        return  switch (est.toUpperCase()){
            case "D" -> estados.Available;
            case "N" -> estados.Not_available;
            default -> null;
        };

    }
    @Named("estadoToString")
    public static String estadoToString(estados est){
        if(est == null) return null;
        return  switch (est){
            case Available -> "Available";
            case Not_available -> "Not_available";
        };
    }
}
