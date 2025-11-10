package com.pelicula.play.persistence.mapper;
import com.pelicula.play.dominio.dto.MovieDto;
import com.pelicula.play.dominio.dto.UpdateMovieDto;
import com.pelicula.play.persistence.entity.MovieEntity;
import org.hibernate.sql.ast.tree.from.TableAliasResolver;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring",uses ={GenreMapper.class, EstadoMapper.class})
public interface MovieMapper {
    @Mapping(source = "titulo", target = "title")
    @Mapping(source = "duracion", target = "duration")
    @Mapping(source = "genero", target = "genre", qualifiedByName = "stringToGenre")
    @Mapping(source = "fecha_streno", target = "releaseData")
    @Mapping(source = "clasificacion", target = "rating")
    @Mapping(source = "estado", target = "state",qualifiedByName = "StringToEstado")
    MovieDto toDto(MovieEntity entity);
    List<MovieDto> toDto(Iterable<MovieEntity> entities);




      //@Mapping(source = "state",target = "estado", qualifiedByName = "estadoToString")
      //@Mapping(source = "duracion", target = "(dto.duration() != null ? Integer.parseInt(dto.duration()) : null)")

      @InheritInverseConfiguration
      @Mapping(source = "genre", target = "genero", qualifiedByName = "genreToString")
      MovieEntity toEntity(MovieDto dto);

      @Mapping(target = "titulo", source = "title")
      @Mapping(target = "fecha_streno", source = "releaseData")
      @Mapping(target = "clasificacion", source = "rating")
      void updateEntityFromDto(UpdateMovieDto updateMovieDto,@MappingTarget MovieEntity entity);






}
