package com.ideasorganizer.backend.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.ideasorganizer.backend.dto.UserDto;
import com.ideasorganizer.backend.model.User;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface UserMapper {
    
    @Mapping(target = "password", ignore = true)
    User toEntity(UserDto userDto);

    List<User> toEntities(List<UserDto> UserDtos);

    UserDto toDto(User user);

    List<UserDto> toDtos(List<User> users);
}
