package com.yourcompany.project.service.converter;

import com.yourcompany.project.dao.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserConverter {

    UserConverter INSTANCE = Mappers.getMapper(UserConverter.class);

    User toEntity(Object dto);

    Object toDto(User entity);
}
