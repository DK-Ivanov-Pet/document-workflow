package com.dmitriy.mapper;

import com.dmitriy.dto.history.HistoryDtoRs;
import com.dmitriy.entity.History;
import org.mapstruct.Mapper;

/**
 * Mapper для истории документа.
 */
@Mapper(componentModel = "spring")
public interface HistoryMapper {

    /**
     * Преобразует сущность History в DTO.
     *
     * @param entity сущность History.
     * @return DTO истории документа.
     */
    HistoryDtoRs toDto(History entity);
}
