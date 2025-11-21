package com.eam.JJO.JJH.y.DAA.mapper;

import com.eam.JJO.JJH.y.DAA.dto.NotificacionDto;
import com.eam.JJO.JJH.y.DAA.models.Notificacion;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface NotificacionMapper {
    NotificacionDto toDto(Notificacion notificacion);
    Notificacion toEntity(NotificacionDto dto);
}