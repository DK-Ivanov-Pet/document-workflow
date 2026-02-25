package com.dmitriy.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Исключение для некорректного типа сортировки.
 */
@AllArgsConstructor
@Getter
public class SortTypeValidationException extends RuntimeException {
    private String sortType;
}
