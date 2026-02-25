package com.dmitriy.mapper;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.entity.Author;
import org.mapstruct.Mapper;

/**
 * Mapper для сущности Author.
 */
@Mapper(componentModel = "spring")
public interface AuthorMapper {

    Author toEntity(AuthorDto dto);
}
