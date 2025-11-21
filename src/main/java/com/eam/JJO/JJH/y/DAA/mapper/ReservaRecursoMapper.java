package com.eam.JJO.JJH.y.DAA.mapper;

import com.eam.JJO.JJH.y.DAA.dto.ReservaRecursosDto;
import com.eam.JJO.JJH.y.DAA.models.ReservaRecursos;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReservaRecursoMapper {
    ReservaRecursosDto toDto(ReservaRecursos rr);
    ReservaRecursos toEntity(ReservaRecursosDto rrDto);
}