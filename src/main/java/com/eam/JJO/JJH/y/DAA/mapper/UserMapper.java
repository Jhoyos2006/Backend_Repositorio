package com.eam.JJO.JJH.y.DAA.mapper;

import com.eam.JJO.JJH.y.DAA.dto.UserDto;
import com.eam.JJO.JJH.y.DAA.models.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(User user);
    User toEntity(UserDto dto);
}