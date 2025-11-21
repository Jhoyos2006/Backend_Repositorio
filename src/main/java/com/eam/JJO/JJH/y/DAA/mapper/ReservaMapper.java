package com.eam.JJO.JJH.y.DAA.mapper;

import com.eam.JJO.JJH.y.DAA.dto.ReservaDto;
import com.eam.JJO.JJH.y.DAA.models.Reserva;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReservaMapper {
    ReservaDto toDto(Reserva reserva);
    Reserva toEntity(ReservaDto dto);
}