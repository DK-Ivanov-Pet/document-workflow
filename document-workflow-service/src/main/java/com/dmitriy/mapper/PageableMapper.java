package com.dmitriy.mapper;

import com.dmitriy.dto.page.PageableRq;
import com.dmitriy.dto.page.util.SortDirection;
import com.dmitriy.exception.SortTypeValidationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.Set;

/**
 * Mapper для конвертации PageableRq в Pageable.
 */
@Component
public class PageableMapper {

    private final Set<String> allowedSortFields = Set.of("id", "name", "author", "createdAt");

    /**
     * Преобразует DTO с параметрами страницы в Pageable.
     *
     * @param dto DTO страницы.
     * @return Pageable объект.
     */
    public Pageable toPageable(PageableRq dto) {
        if (!allowedSortFields.contains(dto.getSort())) {
            throw new SortTypeValidationException(dto.getSort());
        }

        Sort sort = Sort.by(dto.getSort());
        sort = dto.getDirection() == SortDirection.DESC ? sort.descending() : sort.ascending();

        return PageRequest.of(dto.getPage(), dto.getSize(), sort);
    }
}
