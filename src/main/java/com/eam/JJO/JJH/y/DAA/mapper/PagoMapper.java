package com.eam.JJO.JJH.y.DAA.mapper;

import com.eam.JJO.JJH.y.DAA.dto.PagoDto;
import com.eam.JJO.JJH.y.DAA.models.Pago;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PagoMapper {
    PagoDto toDto(Pago pago);
    Pago toEntity(PagoDto dto);
}