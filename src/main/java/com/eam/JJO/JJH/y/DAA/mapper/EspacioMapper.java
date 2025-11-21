package com.eam.JJO.JJH.y.DAA.mapper;

import com.eam.JJO.JJH.y.DAA.dto.EspacioDto;
import com.eam.JJO.JJH.y.DAA.models.Espacio;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EspacioMapper {
    EspacioDto toDto(Espacio espacio);
    Espacio toEntity(EspacioDto spaceDto);
}