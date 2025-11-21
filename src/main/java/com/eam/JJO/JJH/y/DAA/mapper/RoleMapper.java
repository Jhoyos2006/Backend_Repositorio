package com.eam.JJO.JJH.y.DAA.mapper;

import com.eam.JJO.JJH.y.DAA.dto.RoleDto;
import com.eam.JJO.JJH.y.DAA.models.Role;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RoleMapper {
    RoleDto toDto(Role role);
    Role toEntity(RoleDto roleDto);
}