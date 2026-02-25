package com.dmitriy.dto.page;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * DTO страницы с результатами.
 */
@Data
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> content;
    private int page;
    private int size;
    private long totalElements;
    private int totalPages;
    private boolean hasNext;
    private boolean hasPrevious;
}
