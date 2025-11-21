package com.eam.JJO.JJH.y.DAA.mapper;

import com.eam.JJO.JJH.y.DAA.dto.RecursoDto;
import com.eam.JJO.JJH.y.DAA.models.Recurso;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RecursoMapper {
    RecursoDto toDto(Recurso recurso);
    Recurso toEntity(RecursoDto dto);
}